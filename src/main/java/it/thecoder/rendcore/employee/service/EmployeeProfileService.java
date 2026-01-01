package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import io.ebean.ExpressionList;
import io.ebean.PagedList;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.config.SecurityConfig;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.*;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeProfileRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.utils.SecurityUtils;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.UUID;

@ApplicationScoped
@Slf4j
public class EmployeeProfileService {

    @Inject
    Database db;

    @Inject
    EmployeePositionService employeePositionService;

    @Inject
    EmployeeContractService employeeContractService;

    @Inject
    EmployeeNumberGenerator employeeNumberGenerator;

    @Inject
    SecurityConfig securityConfig;

    private static final String PLACEHOLDER_FOR_DELETE_PROFILE = "ANONYMIZED";
    private static final String PHONENUMBER_FOR_DELETE_PROFILE = "000000000000000";

    private static final String UPDATE_ERROR_MESSAGE = "Error while updating employee profile. Try again later.";


    public UUID createEmployeeProfile(InsertEmployeeProfileDTO dto) {
        log.info("createEmployeeProfile: Creating employee profile");
        try (Transaction tx = db.beginTransaction()) {
            EmployeeProfile ep = dto.toEntity();
            ep.setEmployeeNumber(employeeNumberGenerator.generateEmployeeNumber());
            ep.insert(tx);
            UUID employeeId = ep.getId();
            employeePositionService.createEmployeePositionNotransaction(dto.getEmployeePositionDTO(), employeeId, tx);
            employeeContractService.createEmployeeContractNoTransaction(dto.getContractDTO(), employeeId, tx);
            tx.commit();
            return ep.getId();
        } catch (Exception e) {
            log.error("createEmployeeProfile: Error while creating new employee profile. Error message: {}", e.getMessage());
            throw new ServiceException("Error while creating new employee profile. Try again later.");
        }
    }

    public PagedResultDTO<BaseDetailEmployeeProfileDTO> findEmployeeProfile(SearchEmployeeProfileRequest request) {
        ExpressionList<EmployeeProfile> queryEP = db.find(EmployeeProfile.class)
                .setLabel("findEmployeeProfile")
                .where()
                .eq("archived",false);

        request.filterBuilder(queryEP);
        request.pagination(queryEP, "firstname ASC, lastname ASC, fiscal_code ASC");

        PagedList<EmployeeProfile> employeeProfilePagedList = queryEP.findPagedList();
        return PagedResultDTO.of(employeeProfilePagedList, BaseDetailEmployeeProfileDTO::of);
    }

        public DetailEmployeeProfileDTO getEmployeeProfile(UUID id){
        log.info("getEmployeeProfile: Getting employee profile with id: {}", id);
        EmployeeProfile  ep = getEmployeeProfileById(id);
        DetailEmployeeProfileDTO dto = DetailEmployeeProfileDTO.of(ep);
        dto.setPositionDTO(employeePositionService.getEmployeePositionByEmployeeProfile(id));
        dto.setContractDTO(employeeContractService.getLastEmployeeContractByEmployeeProfile(id));
        return dto;
    }

    public SummaryEmployeeProfileDTO getSummaryEmployeeProfile(UUID id){
        log.info("getSummaryEmployeeProfile: Getting employee profile with id: {}", id);
        return SummaryEmployeeProfileDTO.of(getEmployeeProfileById(id));
    }


    public UUID updateEmployeeProfile(UUID id, UpdateEmployeeProfileDTO dto){
        log.info("updateEmployeeProfile: Updating employee profile");
        EmployeeProfile employeeProfile = getEmployeeProfileById(id);
        try (Transaction tx = db.beginTransaction()) {
            dto.toUpdate(employeeProfile);
            employeeProfile.save(tx);
            tx.commit();
            return employeeProfile.getId();
        } catch (Exception e) {
            log.error("updateEmployeeProfile: Error while updating employee profile with io: {}. Error message: {}", id, e.getMessage());
            throw new ServiceException(UPDATE_ERROR_MESSAGE);
        }
    }

        public void softDeleteEmployeeProfile (UUID id){
            log.info("softDeleteEmployeeProfile: Deleting employee profile with id: {}", id);
            EmployeeProfile employeeProfile = getEmployeeProfileById(id);
            try (Transaction tx = db.beginTransaction()) {
                archiveEmployee(employeeProfile,tx);
                employeeProfile.save(tx);
                tx.commit();
            } catch (Exception e) {
                log.error("softDeleteEmployeeProfile: Error while deleting employee profile with io: {}. Error message: {}", id, e.getMessage());
                throw new ServiceException(UPDATE_ERROR_MESSAGE);
            }
        }

    public void deleteEmployeeProfile(UUID id){
        log.info("deleteEmployeeProfile: Deleting employee profile with id: {}", id);
        EmployeeProfile employeeProfile = getEmployeeProfileById(id);
        try (Transaction tx = db.beginTransaction()) {
            archiveEmployee(employeeProfile,tx);
            employeeProfile.setFirstname(PLACEHOLDER_FOR_DELETE_PROFILE);
            employeeProfile.setLastname(PLACEHOLDER_FOR_DELETE_PROFILE);
            employeeProfile.setEmail(PLACEHOLDER_FOR_DELETE_PROFILE);
            employeeProfile.setPhoneNumber(PHONENUMBER_FOR_DELETE_PROFILE);
            employeeProfile.setFiscalCode(SecurityUtils.hashSha256(securityConfig.hmacSecret(), employeeProfile.getFiscalCode()));
            employeeProfile.setBirthDate(LocalDate.of(1900, 1, 1));
            employeeProfile.save(tx);
            tx.commit();
        }catch (Exception e) {
            log.error("deleteEmployeeProfile: Error while deleting employee profile with io: {}. Error message: {}", id, e.getMessage());
            throw new ServiceException(UPDATE_ERROR_MESSAGE);
        }
    }

    public boolean employeeNumberExistence(String employeeNumber) {
        return db.find(EmployeeProfile.class)
                .setLabel("employeeNumberExistence")
                .where()
                .eq("employeeNumber", employeeNumber)
                .exists();
    }

    public long countEmployeeProfiles(){
        return db.find(EmployeeProfile.class)
                .setLabel("countEmployeeProfiles")
                .where()
                .findCount();
    }

    private void archiveEmployee(EmployeeProfile employeeProfile,Transaction tx){
        employeeProfile.setArchived(true);
        employeePositionService.softDeleteEmployeePosition(employeeProfile.getId(), tx);
        employeeContractService.terminateEmployeeContract(employeeProfile.getId(), tx);
    }

    private EmployeeProfile getEmployeeProfileById(UUID id){
        return db.find(EmployeeProfile.class)
                .setLabel("getEmployeeProfileById")
                .where()
                .idEq(id)
                .findOneOrEmpty()
                .orElseThrow(() -> {
                    log.error("getEmployeeProfileById: Error no employee profile with id: {}", id);
                    return new NotFoundException("Error no employee profile with id: " + id);
                });
    }



}

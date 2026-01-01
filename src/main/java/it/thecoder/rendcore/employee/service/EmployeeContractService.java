package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import io.ebean.ExpressionList;
import io.ebean.PagedList;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeContractRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeeContract;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.UUID;

@ApplicationScoped
@Slf4j
public class EmployeeContractService {

    @Inject
    Database db;


    public void createEmployeeContractNoTransaction(InsertEmployeeContractDTO dto, UUID employeeId, Transaction tx) {
        log.info("createEmployeeContractNoTransaction: Creating employee contract ");
        try {
            EmployeeContract ec = dto.toEntity();
            ec.setEmployeeProfile(db.reference(EmployeeProfile.class, employeeId));
            ec.insert(tx);
        } catch (Exception e) {
            log.error("createEmployeeContractNoTransaction: Error while creating new employee contract for employee profile {} . Error message: {}", employeeId, e.getMessage());
            throw new ServiceException("Error while creating new employee contract. Try again later.");
        }
    }

    public UUID createEmployeeContract(UUID employeeId, InsertEmployeeContractDTO dto){
        log.info("createEmployeeContract: Creating employee contract ");
        try(Transaction tx = db.beginTransaction()) {
            EmployeeContract ec = dto.toEntity();
            ec.setEmployeeProfile(db.reference(EmployeeProfile.class,employeeId));
            ec.insert(tx);
            closeOngoingContractForEmployeeId(employeeId,ec.getStartDate(),tx);
            tx.commit();
            return ec.getId();
        }catch (Exception e) {
            log.error("createEmployeeContract: Error while creating new employee contract for employee profile {} . Error message: {}", employeeId, e.getMessage());
            throw new ServiceException("Error while creating new employee contract. Try again later.");
        }
    }

    public void deleteEmployeeContract(UUID id, UUID employeeId) {
        log.info("deleteEmployeeContract: Deleting employee contract {}, for employee {}",id,employeeId);
        try(Transaction tx = db.beginTransaction()) {
            EmployeeContract ec = getEmployeeContractByIdAndEmployeeId(id,employeeId);
            ec.delete(tx);
            tx.commit();
        }catch (Exception e) {
            log.error("deleteEmployeeContract: Error while deleting employee contract for employee profile {} . Error message: {}", employeeId, e.getMessage());
            throw new ServiceException("Error while deleting employee contract. Try again later.");
        }
    }

    public PagedResultDTO<DetailEmployeeContractDTO> findEmployeeContractByEmployeeProfile(UUID employeeId, SearchEmployeeContractRequest request) {
        log.info("findEmployeeContractByEmployeeProfile: Starting findEmployeeContractByEmployeeProfile");
        ExpressionList<EmployeeContract> query = db.find(EmployeeContract.class)
                .setLabel("findEmployeeContractByEmployeeProfile")
                .where()
                .eq("employeeProfile.id",employeeId);

        request.filterBuilder(query);
        request.pagination(query);

        PagedList<EmployeeContract> employeeContractPagedList = query.findPagedList();
        return PagedResultDTO.of(employeeContractPagedList,DetailEmployeeContractDTO::of);
    }

    public DetailEmployeeContractDTO getLastEmployeeContractByEmployeeProfile(UUID employeeId) {
        log.info("getEmployeeContractByEmployeeProfile: Starting  retrieving employee contract ");
        return DetailEmployeeContractDTO.of(getEmployeeContractByEmployeeProfileId(employeeId));
    }

    public DetailEmployeeContractDTO getEmployeeContract(UUID id, UUID employeeId) {
        log.info("getEmployeeContractById: Starting  retrieving employee contract ");
        EmployeeContract employeeContract = getEmployeeContractByIdAndEmployeeId(id,employeeId);
        return DetailEmployeeContractDTO.of(employeeContract);
    }

    public void terminateEmployeeContract(UUID employeeId, Transaction tx) {
        log.info("terminateEmployeeContract: Terminating employee contract ");
        EmployeeContract employeeContract = getEmployeeContractByEmployeeProfileId(employeeId);
        employeeContract.setEndDate(LocalDate.now());
        employeeContract.save(tx);
    }


    private EmployeeContract getEmployeeContractByIdAndEmployeeId(UUID id,UUID  employeeId) {
        return db.find(EmployeeContract.class)
                .setLabel("getEmployeeContractByIdAndEmployeeId")
                .where()
                .idEq(id)
                .eq("employeeProfile.id", employeeId)
                .setMaxRows(1)
                .findOneOrEmpty()
                .orElseThrow(() -> {
                    log.error("getEmployeeContractByIdAndEmployeeId: Error no employee contract with id: {}", id);
                    return new NotFoundException("Error no employee contract found.");
                });
    }

    private EmployeeContract getEmployeeContractByEmployeeProfileId(UUID employeeId) {
        return db.find(EmployeeContract.class)
                .setLabel("getEmployeeContractByEmployeeProfileId")
                .where()
                .eq("employeeProfile.id", employeeId)
                .orderBy("start_date DESC")
                .setMaxRows(1)
                .findOneOrEmpty()
                .orElseThrow(() -> {
                    log.error("getEmployeeContractByEmployeeProfileId: Error no employee contract for employee profile with id: {}", employeeId);
                    return new NotFoundException("Error no employee contract for this employee profile found.");
                });
    }

    private void closeOngoingContractForEmployeeId(UUID employeeId, LocalDate newContractStartDate, Transaction tx){
        db.find(EmployeeContract.class)
                .setLabel("getOngoingContractByEmployeeId")
                .where()
                .eq("employeeProfile.id", employeeId)
                .isNull("endDate")
                .orderBy("startDate DESC")
                .setMaxRows(1)
                .findOneOrEmpty()
                .ifPresent(contract -> {
                    contract.setEndDate(newContractStartDate.minusDays(1));
                    contract.update(tx);
                });
    }

}

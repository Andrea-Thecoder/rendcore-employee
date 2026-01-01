package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.dto.employee.position.DetailemployeePositionDTO;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.EmployeePosition;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.extern.slf4j.Slf4j;

import java.util.UUID;

@ApplicationScoped
@Slf4j
public class EmployeePositionService {

    @Inject
    Database db;

    @Inject
    EmployeeContractService employeeContractService;

    public void createEmployeePositionNotransaction(InsertEmployeePositionDTO dto, UUID employeeId, Transaction tx) {
        log.info("createEmployeePositionNotransaction: Creating employee position");
        try {
            EmployeePosition employeePosition = dto.toEntity();
            employeePosition.setEmployeeProfile(db.reference(EmployeeProfile.class, employeeId));
            employeePosition.insert(tx);

        } catch (Exception e) {
            log.error("createEmployeePositionNotransaction: Error while creating new employee position for employee profile {}. Error message: {}", employeeId, e.getMessage());
            throw new ServiceException("Error while creating new employee position. Try again later.");
        }
    }

    public DetailemployeePositionDTO getEmployeePositionByEmployeeProfile(UUID employeeId){
        log.info("getEmployeePositionByEmployeeProfile: Starting  retrieving employee position for profile {}", employeeId);
        return DetailemployeePositionDTO.of(getEmployeePositionByEmployeeProfileId(employeeId));
    }


    public void softDeleteEmployeePosition(UUID employeeId, Transaction tx) {
        log.info("softDeleteEmployeePosition: Deleting employee position for profile {}", employeeId);
            EmployeePosition employeePosition = getEmployeePositionByEmployeeProfileId(employeeId);
            employeePosition.setStatus(EmployeeStatus.TERMINATED);
        employeePosition.update(tx);
    }

    public void updateEmployeePosition(UUID employeeId, InsertEmployeePositionDTO dto){
        log.info("updateEmployeePosition: Updating employee position for profile {}", employeeId);
        EmployeePosition employeePosition = getEmployeePositionByEmployeeProfileId(employeeId);
        try(Transaction tx = db.beginTransaction()) {
            dto.toUpdate(employeePosition);
            employeePosition.update(tx);
            tx.commit();
        }catch (Exception e) {
            log.error("updateEmployeePosition: Error while creating new employee position . Error message: {}", e.getMessage());
            throw new ServiceException("Error while updating employee position. Try again later.");
        }
    }

    private EmployeePosition getEmployeePositionByEmployeeProfileId(UUID employeeId){
        return db.find(EmployeePosition.class)
                .setLabel("getEmployeePositionById")
                .where()
                .eq("employeeProfile.id",employeeId)
                .findOneOrEmpty()
                .orElseThrow(() -> {
                    log.error("getEmployeePositionById: Error no employee position for employee profile with id: {}", employeeId);
                    return new NotFoundException("Error no employee position for employee profile id: " + employeeId);
                });
    }
}


package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import it.thecoder.rendcore.employee.dto.lookup.ContractScheduleTypeDTO;
import it.thecoder.rendcore.employee.dto.lookup.LookupDTO;
import it.thecoder.rendcore.employee.model.ContractScheduleType;
import it.thecoder.rendcore.employee.model.EmploymentType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@ApplicationScoped
@Slf4j

public class LookupService {

    @Inject
    Database db;


    public List<LookupDTO> findEmploymentType() {
        log.info("findEmploymentType: Starting find employment type request");
        return db.find(EmploymentType.class).findList().stream().map(LookupDTO::of).toList();
    }

    public List<ContractScheduleTypeDTO> findContractScheduleType() {
        log.info("findContractScheduleType: Starting find contract schedule type request");
        return db.find(ContractScheduleType.class).findList().stream().map(ContractScheduleTypeDTO::of).toList();
    }


}

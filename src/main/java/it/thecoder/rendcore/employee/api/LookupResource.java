package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.lookup.ContractScheduleTypeDTO;
import it.thecoder.rendcore.employee.dto.lookup.LookupDTO;
import it.thecoder.rendcore.employee.service.LookupService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Tag(name = "API Lookup")
@Path("lookup")
@Slf4j
public class LookupResource {

    @Inject
    LookupService lookupService;

    @GET
        @Path("employment-type")
    @Operation(
            summary = "Find Employment Type",
            description = "API for Find all Employment Type "
    )
    public List<LookupDTO> findEmploymentType(){
        log.info("LookupResource- findEmploymentType");
        return lookupService.findEmploymentType();
    }

    @GET
    @Path("/contract-schedule-type")
    @Operation(
            summary = "Find Contract Schedule Type",
            description = "API for Find all Contract Schedule Type "
    )
    public List<ContractScheduleTypeDTO> findContractScheduleType(){
        log.info("LookupResource- findContractScheduleType");
        return lookupService.findContractScheduleType();
    }
}

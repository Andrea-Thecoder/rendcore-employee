package it.thecoder.rendcore.employee.api;


import it.thecoder.rendcore.employee.dto.employee.profile.SummaryEmployeeProfileDTO;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.UUID;

@Tag(name = "API Employee Integration")
@Path("integration/employee")
@Slf4j
public class EmployeeIntegrationResource {

    @Inject
    EmployeeProfileService employeeProfileService;


    @GET
    @Path("{id}")
    @Operation(
            summary = "Get Employee Profile by ID",
            description = "API for get basic data for Employee Profile by ID."
    )
    public SummaryEmployeeProfileDTO getEmployeeProfileById(
            @PathParam("id") UUID id
    ) {
        log.info("EmployeeIntegrationResource - getEmployeeProfileById");
        return employeeProfileService.getSummaryEmployeeProfile(id);
    }



}

package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.BaseDetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.DetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.InsertEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.UpdateEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeProfileRequest;
import it.thecoder.rendcore.employee.service.EmployeeProfileService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.UUID;

@Tag(name = "API Employee Profile")
@Path("employee-profile")
@Slf4j
public class EmployeeProfileResource {

    @Inject
    EmployeeProfileService employeeProfileService;

    @GET
    @Operation(
            summary = "Find Employee Profile",
            description = "API for finding all Employee Profile, not archived. Can be Filtered"
    )
    public PagedResultDTO<BaseDetailEmployeeProfileDTO> findEmployeeProfile(
            @BeanParam SearchEmployeeProfileRequest request
            ){
        log.info("EmployeeProfileResource - findEmployeeProfile");
        return employeeProfileService.findEmployeeProfile(request);
    }

    @GET
    @Path("{id}")
    @Operation(
            summary = "Get Employee Profile by ID",
            description = "API for get full Employee Profile by ID. Contains Employee Position and Contract."
    )
    public DetailEmployeeProfileDTO getEmployeeProfile(
            @PathParam("id")UUID id
            ){
        log.info("EmployeeProfileResource - getEmployeeProfile");
        return employeeProfileService.getEmployeeProfile(id);
    }

    @POST
    @Operation(
            summary = "Create new Employee Profile",
            description = "API for create a new Employee Profile. Include the creation of Employee Position and Contract for this profile."
    )
    public SimpleResultDTO<UUID> createEmployeeProfile(
            @Valid InsertEmployeeProfileDTO dto
    ){
        log.info("EmployeeProfileResource - createEmployeeProfile");
        return SimpleResultDTO.<UUID>builder()
                .payload(employeeProfileService.createEmployeeProfile(dto))
                .message("Employee Profile created successfully")
                .build();
    }

    @PUT
    @Path("{id}")
    @Operation(
            summary = "Update Employee Profile",
            description = "API for update Employee Profile email and phone number. "
    )
    public SimpleResultDTO<UUID> updateEmployeeProfile(
            @PathParam("id") UUID id,
            @Valid UpdateEmployeeProfileDTO dto
            ){
        log.info("EmployeeProfileResource - updateEmployeeProfile");
        return SimpleResultDTO.<UUID>builder()
                .payload(employeeProfileService.updateEmployeeProfile(id, dto))
                .message("Employee Profile updated successfully")
                .build();
    }

    @DELETE
    @Path("{id}/archive")
    @Operation(
            summary = "Archive Employee Profile",
            description = "API for flag archived Employee Profile. "
    )
    public SimpleResultDTO<Void> archiveEmployeeProfile(
            @PathParam("id") UUID id
    ){
        log.info("EmployeeProfileResource - archiveEmployeeProfile");
        employeeProfileService.softDeleteEmployeeProfile(id);
        return SimpleResultDTO.<Void>builder()
                .message("Employee Profile archived successfully.")
                .build();
    }

    @DELETE
    @Path("{id}")
    @Operation(
            summary = "Delete Employee Profile",
            description = "API deleting Employee Profile using GDPR rules. "
    )
    public SimpleResultDTO<Void> deleteEmployeeProfile(
            @PathParam("id") UUID id
    ){
        log.info("EmployeeProfileResource - deleteEmployeeProfile");
        employeeProfileService.deleteEmployeeProfile(id);
        return SimpleResultDTO.<Void>builder()
                .message("Employee Profile deleted successfully.")
                .build();
    }
}

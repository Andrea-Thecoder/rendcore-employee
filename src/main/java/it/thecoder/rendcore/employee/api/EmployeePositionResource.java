package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.service.EmployeePositionService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.UUID;

@Tag(name = "API Employee Position")
@Path("employee-position")
@Slf4j
public class EmployeePositionResource {

    @Inject
    EmployeePositionService employeePositionService;


    @PUT
    @Path("{employee_id}")
    @Operation(
            summary = "Update employee position",
            description = "API for update employee position."
    )
    public SimpleResultDTO<Void> updateEmployeePosition (
            @PathParam("employee_id")UUID employeeId,
            @Valid InsertEmployeePositionDTO dto
            ){
        log.info("EmployeePositionResource - updateEmployeePosition");
        employeePositionService.updateEmployeePosition(employeeId,dto);
        return SimpleResultDTO.<Void>builder()
                .message("Employee position updated")
                .build();
    }

}

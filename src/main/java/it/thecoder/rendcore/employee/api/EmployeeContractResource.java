package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeContractRequest;
import it.thecoder.rendcore.employee.service.EmployeeContractService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.UUID;

@Tag(name = "API Employee Contract")
@Path("employee-contract")
@Slf4j
public class EmployeeContractResource {

    @Inject
    EmployeeContractService employeeContractService;

    @GET
    @Path("{employee_id}")
    @Operation(
            summary = "find employee contract for employee profile",
            description = "API for find all employee contract for an employee profile. Can be filtered."
    )
    public PagedResultDTO<DetailEmployeeContractDTO> findEmplyeeContract(
            @PathParam("employee_id") UUID employeeId,
            @BeanParam SearchEmployeeContractRequest request
    ) {
        log.info("EmployeeContractResource - findEmplyeeContract");
        return employeeContractService.findEmployeeContractByEmployeeProfile(employeeId, request);
    }

    @GET
    @Path("{id}/{employee_id}")
    @Operation(
            summary = "get employee contract for employee profile",
            description = "API for get employee contract for an employee profile. "
    )
    public DetailEmployeeContractDTO getEmployeeContract(
            @PathParam("id") UUID id,
            @PathParam("employee_id") UUID employeeId
    ) {
        log.info("EmployeeContractResource - getEmployeeContract");
        return employeeContractService.getEmployeeContract(id, employeeId);
    }

    @POST
    @Path("{employee_id}")
    @Operation(
            summary = "Create employee contract for employee profile",
            description = "API for Create new employee contract for an employee profile."
    )
    public SimpleResultDTO<UUID> createEmployeeContract(
            @PathParam("employee_id") UUID emplyeeId,
            @Valid InsertEmployeeContractDTO dto
    ) {
        log.info("EmployeeContractResource - createEmployeeContract");
        return SimpleResultDTO.<UUID>builder()
                .payload(employeeContractService.createEmployeeContract(emplyeeId, dto))
                .message("Employee Contract created successfully")
                .build();
    }

    @DELETE
    @Path("{employee_id}/{id}")
    @Operation(
            summary = "Delete employee contract for employee profile",
            description = "API for Delete employee contract for an employee profile."
    )
    public SimpleResultDTO<Void> deleteEmployeeContract(
            @PathParam("employee_id") UUID emplyeeId,
            @PathParam("id") UUID id
    ) {
        log.info("EmployeeContractResource - deleteEmployeeContract");
        employeeContractService.deleteEmployeeContract(id,emplyeeId);
        return SimpleResultDTO.<Void>builder()
                .message("Employee Contract deleted successfully")
                .build();
    }


}

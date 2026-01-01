package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.contracttype.DetailContractTypeDTO;
import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.service.ContractTypeService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Tag(name = "API Contract Type")
@Path("contract")
@Slf4j
public class ContractTypeResource {

    @Inject
    ContractTypeService contractTypeService;

    @GET
    @Operation(
            summary = "Find Contract Type",
            description = "API for find all contract type. Can be filtered."
    )
    public PagedResultDTO<DetailContractTypeDTO> findContractType(
            @BeanParam SearchContractTypeRequest request
    ) {
        log.info("ContractLevelTypeResource - findContractType");
        return contractTypeService.findContractType(request);
    }

    @POST
    @Operation(
            summary = "Create new Contract Type",
            description = "API for Create new contract type."
    )
    public SimpleResultDTO<String> createContractType(
            @Valid InsertContractTypeDTO dto
    ) {
        log.info("ContractLevelTypeResource - createContractType");
        return SimpleResultDTO.<String>builder()
                .payload(contractTypeService.createContractType(dto))
                .message("Contract Type Created")
                .build();
    }

    @DELETE
    @Path("{code}")
    @Operation(
            summary = "delete Contract Type",
            description = "API for delete a contract type."
    )
    public SimpleResultDTO<Void> deleteContractType(
            @PathParam("code") String code
    ) {
        log.info("ContractLevelTypeResource - deleteContractType");
        contractTypeService.deleteContractType(code);
        return SimpleResultDTO.<Void>builder()
                .message("Contract Type deleted")
                .build();
    }

}

package it.thecoder.rendcore.employee.api;

import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractLevelRequest;
import it.thecoder.rendcore.employee.service.ContractLevelTypeService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import lombok.extern.slf4j.Slf4j;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Tag(name = "API Contract Level Type")
@Path("contract-level")
@Slf4j
public class ContractLevelTypeResource {

    @Inject
    ContractLevelTypeService contractLevelTypeService;


    @GET
    @Operation(
            summary = "Find Contract Level",
            description = "API for find all contract level. Can be filtered."
    )
    public PagedResultDTO<DetailContractLevelTypeDTO> findContractLevel(
            @BeanParam SearchContractLevelRequest request
    ) {
        log.info("ContractLevelTypeResource - findContractLevel");
        return contractLevelTypeService.findContractLevelType(request);
    }

    @POST
    @Operation(
            summary = "Create new Contract Level",
            description = "API for Create new contract level."
    )
    public SimpleResultDTO<String> createContractLevel(
            @Valid InsertContractLevelTypeDTO dto
    ) {
        log.info("ContractLevelTypeResource - createContractLevel");
        return SimpleResultDTO.<String>builder()
                .payload(contractLevelTypeService.createContractLevelType(dto))
                .message("Contract Level Type Created")
                .build();
    }

    @PUT
    @Path("{code}")
    @Operation(
            summary = "Update Contract Level",
            description = "API for update contract Level RAL."
    )
    public SimpleResultDTO<String> updateContractLevelRal(
            @PathParam("code") String code,
            @Valid InsertContractLevelTypeDTO dto
    ) {
        log.info("ContractLevelTypeResource - updateContractLevelRal");
        return SimpleResultDTO.<String>builder()
                .payload(contractLevelTypeService.updateContractLevelRal(code, dto))
                .message("Contract Level Type updated")
                .build();
    }

    @DELETE
    @Path("{code}")
    @Operation(
            summary = "delete Contract Level",
            description = "API for delete a contract Level."
    )
    public SimpleResultDTO<Void> deleteContractLevel(
            @PathParam("code") String code
    ) {
        log.info("ContractLevelTypeResource - deleteContractLevel");
        contractLevelTypeService.deleteContractLevelType(code);
        return SimpleResultDTO.<Void>builder()
                .message("Contract Level Type deleted")
                .build();
    }


}

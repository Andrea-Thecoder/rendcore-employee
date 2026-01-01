package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import io.ebean.ExpressionList;
import io.ebean.PagedList;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contracttype.DetailContractTypeDTO;
import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.ContractType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.extern.slf4j.Slf4j;

@ApplicationScoped
@Slf4j
public class ContractTypeService {

    @Inject
    Database db;


    public PagedResultDTO<DetailContractTypeDTO> findContractType(SearchContractTypeRequest request) {
        log.info("findContractType: Starting find contract ");
        ExpressionList<ContractType> query = db.find(ContractType.class)
                .setLabel("findContractType")
                .where();

        request.filterBuilder(query);
        request.pagination(query, "name ASC");

        PagedList<ContractType> contractLevelTypePagedList = query.findPagedList();
        return PagedResultDTO.of(contractLevelTypePagedList, DetailContractTypeDTO::of);
    }

    public String createContractType(InsertContractTypeDTO dto) {
        log.info("createContractType: Starting adding new contract level ");
        try (Transaction tx = db.beginTransaction()) {
            ContractType clt = dto.toEntity();
            clt.insert(tx);
            tx.commit();
            return clt.getCode();

        } catch (Exception e) {
            log.error("createContractType: Error while creating a new contract type. Error message: {}", e.getMessage());
            throw new ServiceException("Error while creating new contract type. Try again later.");
        }
    }


    public void deleteContractType(String code) {
        log.info("deleteContractType: Starting delete contract level ");
        ContractType clt = getContractTypeByCode(code);
        try (Transaction tx = db.beginTransaction()) {
            clt.delete(tx);
            tx.commit();
        } catch (Exception e) {
            log.error("deleteContractType: Error while deleting contract type. Error message: {}", e.getMessage());
            throw new ServiceException("Error while deleting contract type. Try again later.");
        }
    }


    private ContractType getContractTypeByCode(String code) {
        return db.find(ContractType.class)
                .setLabel("getContractTypeByCode")
                .where()
                .idEq(code)
                .findOneOrEmpty()
                .orElseThrow(() -> {
                    log.error("getContractTypeByCode: Error contract type by code {} , not found", code);
                    return new NotFoundException("Error contract type not found");
                });
    }


}

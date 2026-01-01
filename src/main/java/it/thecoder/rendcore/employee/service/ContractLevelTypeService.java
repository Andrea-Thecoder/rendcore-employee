package it.thecoder.rendcore.employee.service;

import io.ebean.Database;
import io.ebean.ExpressionList;
import io.ebean.PagedList;
import io.ebean.Transaction;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractLevelRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.ContractLevelType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotFoundException;
import lombok.extern.slf4j.Slf4j;

@ApplicationScoped
@Slf4j

public class ContractLevelTypeService {

    @Inject
    Database db;


    public PagedResultDTO<DetailContractLevelTypeDTO> findContractLevelType (SearchContractLevelRequest request){
        log.info("findContractLevelTypeDTO: Starting find contract ");
        ExpressionList<ContractLevelType> query = db.find(ContractLevelType.class)
                .setLabel("findContractLevelType")
                .where();

        request.filterBuilder(query);
        request.pagination(query,"code ASC");

        PagedList<ContractLevelType> contractLevelTypePagedList = query.findPagedList();
        return PagedResultDTO.of(contractLevelTypePagedList,DetailContractLevelTypeDTO::of);
    }

    public String createContractLevelType(InsertContractLevelTypeDTO dto){
        log.info("createContractLevelType: Starting adding new contract level ");
        try(Transaction tx = db.beginTransaction()) {
            ContractLevelType clt = dto.toEntity();
            clt.insert(tx);
            tx.commit();
            return clt.getCode();

        }catch (Exception e){
            log.error("createContractLevelType: Error while creating a new contract level. Error message: {}",e.getMessage());
            throw new ServiceException("Error while creating new contract level. Try again later.");
        }
    }


    public String updateContractLevelRal(String code, InsertContractLevelTypeDTO dto){
        log.info("updateContractLevelRal: Starting update contract level ");
        ContractLevelType clt = getContractLevelTypeByCode(code);
        try(Transaction tx = db.beginTransaction()) {
            if(dto.getMaxRal().compareTo(clt.getMinRal()) < 0) {
                log.error("updateContractLevelRal: Error while updating contract level, max ral must be greater than or equal to the min ral");
                throw new ServiceException("Error while updating contract level. Try again later.");
            }
            dto.toUpdate(clt);
            clt.save(tx);
            tx.commit();
            return clt.getCode();
        }catch (Exception e){
            log.error("updateContractLevelRal: Error while updating contract level. Error message: {}",e.getMessage());
            throw new ServiceException("Error while updating contract level. Try again later.");
        }
    }

    public void deleteContractLevelType(String code){
        log.info("deleteContractLevelType: Starting delete contract level ");
        ContractLevelType clt = getContractLevelTypeByCode(code);
        try(Transaction tx = db.beginTransaction()) {
            clt.delete(tx);
            tx.commit();
        }catch (Exception e){
            log.error("deleteContractLevelType: Error while deleting contract level. Error message: {}",e.getMessage());
            throw new ServiceException("Error while deleting contract level. Try again later.");
        }
    }


    public ContractLevelType getContractLevelTypeByCode(String code){
        return db.find(ContractLevelType.class)
                .setLabel("getContractLevelTypeByCode")
                .where()
                .idEq(code)
                .findOneOrEmpty()
                .orElseThrow(()->{
                    log.error("getContractLevelTypeByCode: Error contract level by code {} , not found",code);
                    return new NotFoundException("Error contract level not found");
                });
    }
}

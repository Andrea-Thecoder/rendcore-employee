package it.thecoder.rendcore.integration.factory;

import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ContractLevelTypeDTOFactory {


    public static  InsertContractLevelTypeDTO createInsertDto(){
        InsertContractLevelTypeDTO dto = new InsertContractLevelTypeDTO();
        dto.setCode("CLT_TEST");
        dto.setDescription("Contract Level Test");
        dto.setMinRal(BigDecimal.valueOf(25000));
        dto.setMaxRal(BigDecimal.valueOf(35000));
        return dto;
    }

    public static List<InsertContractLevelTypeDTO> createWrongInsertDtos(){
        List<InsertContractLevelTypeDTO> list = new ArrayList<>();
        InsertContractLevelTypeDTO dto1 = new InsertContractLevelTypeDTO();
        dto1.setCode("CLT_TEST");
        dto1.setDescription("Contract Level Test");
        dto1.setMaxRal(BigDecimal.valueOf(35000));
        list.add(dto1);
        InsertContractLevelTypeDTO dto2 = new InsertContractLevelTypeDTO();
        dto2.setCode("CLT_TEST");
        dto2.setDescription("");
        dto2.setMinRal(BigDecimal.valueOf(25000));
        list.add(dto2);
        InsertContractLevelTypeDTO dto3 = new InsertContractLevelTypeDTO();
        dto3.setDescription("Contract Level Test");
        dto2.setMinRal(BigDecimal.valueOf(25000));
        dto3.setMaxRal(BigDecimal.valueOf(35000));
        list.add(dto3);
        return list;
    }
}

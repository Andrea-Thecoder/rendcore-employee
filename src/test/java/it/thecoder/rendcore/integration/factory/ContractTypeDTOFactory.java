package it.thecoder.rendcore.integration.factory;

import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.integration.utils.TestConstants;

import java.util.ArrayList;
import java.util.List;

public class ContractTypeDTOFactory {

    public static InsertContractTypeDTO createInsertDto() {
        InsertContractTypeDTO dto = new InsertContractTypeDTO();
        dto.setCode(TestConstants.CODE_NAME);
        dto.setName("Contract Type Test");
        dto.setSector("IT");
        dto.setNotes("Test notes");
        return dto;
    }

    public static List<InsertContractTypeDTO> createWrongInsertDtos() {
        List<InsertContractTypeDTO> list = new ArrayList<>();

        InsertContractTypeDTO dto1 = new InsertContractTypeDTO();
        dto1.setName("Contract Type Test");
        dto1.setSector("IT");
        list.add(dto1);

        InsertContractTypeDTO dto2 = new InsertContractTypeDTO();
        dto2.setCode(TestConstants.CODE_NAME);
        dto2.setName("");
        dto2.setSector("IT");
        list.add(dto2);

        InsertContractTypeDTO dto3 = new InsertContractTypeDTO();
        dto3.setCode(TestConstants.CODE_NAME);
        dto3.setName("Contract Type Test");
        list.add(dto3);

        return list;
    }

}

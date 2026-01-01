package it.thecoder.rendcore.employee.dto.contracttype;

import it.thecoder.rendcore.employee.model.ContractType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class DetailContractTypeDTO {

    private String code;
    private String name;
    private String sector;
    private String notes;

    public static DetailContractTypeDTO of (ContractType contractType){
        DetailContractTypeDTO dto = new DetailContractTypeDTO();
        dto.setCode(contractType.getCode());
        dto.setName(contractType.getName());
        dto.setSector(contractType.getSector());
        dto.setNotes(contractType.getNotes());
        return dto;
    }
}

package it.thecoder.rendcore.employee.dto.contracttype;

import it.thecoder.rendcore.employee.model.ContractType;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class InsertContractTypeDTO {

    @NotBlank(message = "Code must be valorized.")
    private String code;

    @NotBlank(message = "Name must be valorized.")
    private String name;

    @NotBlank(message = "Sector must be valorized.")
    private String sector;

    private String notes;

    public ContractType toEntity(){
        ContractType contractType = new ContractType();
        contractType.setCode(this.code);
        contractType.setName(this.name);
        contractType.setSector(this.sector);
        contractType.setNotes(this.notes);
        return contractType;
    }
}

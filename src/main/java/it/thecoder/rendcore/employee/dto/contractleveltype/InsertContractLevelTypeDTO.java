package it.thecoder.rendcore.employee.dto.contractleveltype;


import com.fasterxml.jackson.annotation.JsonIgnore;
import it.thecoder.rendcore.employee.model.ContractLevelType;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class InsertContractLevelTypeDTO {

    @NotBlank(message = "Code must be valorized.")
    private String code;

    @NotBlank(message = "Description must be valorized")
    private String description;

    @NotNull(message = "Minimum RAL must be valorized.")
    @Positive(message = "Minimum RAL must be a positive value")
    private BigDecimal minRal;


    @Positive(message = "Maximum RAL must be a positive value")
    private BigDecimal maxRal;


    @AssertTrue(message = "La RAL massima deve essere un valore pari o superiore alla RAL minima.")
    @JsonIgnore
    public boolean checkMaxRal() {
        if (maxRal == null)  return true;
        return maxRal.compareTo(minRal) >= 0;
    }


    public ContractLevelType toEntity(){
        ContractLevelType  clt = new ContractLevelType();
        clt.setCode(code);
        clt.setDescription(description);
        this.toUpdate(clt);
        return clt;
    }

    public void toUpdate(ContractLevelType clt){
        clt.setMinRal(minRal);
        clt.setMaxRal(maxRal);
    }
}

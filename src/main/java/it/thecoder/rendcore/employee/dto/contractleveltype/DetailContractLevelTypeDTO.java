package it.thecoder.rendcore.employee.dto.contractleveltype;

import it.thecoder.rendcore.employee.dto.lookup.LookupDTO;
import it.thecoder.rendcore.employee.model.ContractLevelType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public  class DetailContractLevelTypeDTO extends LookupDTO {

    private BigDecimal minRal;
    private BigDecimal maxRal;

    public static DetailContractLevelTypeDTO of (ContractLevelType clt){
        DetailContractLevelTypeDTO detail = new DetailContractLevelTypeDTO();
        detail.setCode(clt.getCode());
        detail.setDescription(clt.getDescription());
        detail.setMinRal(clt.getMinRal());
        detail.setMaxRal(clt.getMaxRal());
        return detail;
    }


}

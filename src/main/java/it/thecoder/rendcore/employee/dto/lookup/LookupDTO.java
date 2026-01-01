package it.thecoder.rendcore.employee.dto.lookup;

import it.thecoder.rendcore.employee.model.BaseTypeModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public  class LookupDTO  {

    protected String code;
    protected String description;

    public static LookupDTO of (BaseTypeModel lookup) {
        return new LookupDTO(lookup.getCode(), lookup.getDescription());
    }
}

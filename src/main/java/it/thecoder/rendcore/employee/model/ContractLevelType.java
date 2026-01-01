package it.thecoder.rendcore.employee.model;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "contract_level_type")


public class ContractLevelType extends BaseTypeModel {

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal minRal;

    @Column(precision = 12, scale = 2)
    private BigDecimal maxRal;


}

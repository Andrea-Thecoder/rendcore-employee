package it.thecoder.rendcore.employee.dto.employee.contract;

import io.ebean.DB;
import it.thecoder.rendcore.employee.model.*;
import it.thecoder.rendcore.employee.model.enumerator.ContractStability;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class InsertEmployeeContractDTO {


    @NotNull(message = "Employment Type must be valorized")
    private String employmentTypeId;

    @NotNull(message = "Contract Type must be valorized")
    private String contractTypeId;

    @NotNull(message = "Contract Level must be valorized")
    private String contractLevelId;

    @NotNull(message = "Contract Schedule must be valorized")
    private String contractScheduleId;

    @NotNull(message = "Contract stability must be valorized")
    private ContractStability stability;

    @NotNull(message = "Start Date must be valorized")
    private LocalDate startDate;

    @FutureOrPresent(message = "End date must be present or future.")
    private LocalDate endDate;

    @NotNull(message = "Start Date must be valorized")
    @DecimalMin(value = "0.0")
    private BigDecimal ral;

    private String note;

    public EmployeeContract toEntity() {
        EmployeeContract ec = new EmployeeContract();
        ec.setStartDate(this.startDate);
        ec.setContractType(DB.reference(ContractType.class, this.contractTypeId));
        ec.setNote(this.note);
        ec.setEndDate(this.endDate);
        ec.setRal(this.ral);
        ec.setStability(this.stability);
        ec.setContractLevel(DB.reference(ContractLevelType.class, this.contractLevelId));
        ec.setContractSchedule(DB.reference(ContractScheduleType.class, this.contractScheduleId));
        ec.setEmploymentType(DB.reference(EmploymentType.class, this.employmentTypeId));
        return ec;
    }

}

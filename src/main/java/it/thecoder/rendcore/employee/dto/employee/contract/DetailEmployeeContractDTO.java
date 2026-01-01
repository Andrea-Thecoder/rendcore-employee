package it.thecoder.rendcore.employee.dto.employee.contract;

import it.thecoder.rendcore.employee.model.*;
import it.thecoder.rendcore.employee.model.enumerator.ContractStability;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class DetailEmployeeContractDTO {

    private UUID id;
    private EmploymentType employmentType;
    private ContractType contractType;
    private ContractLevelType contractLevel;
    private ContractScheduleType contractSchedule;
    private ContractStability stability;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal ral;
    private String note;

    public static DetailEmployeeContractDTO of(EmployeeContract employeeContract){
        DetailEmployeeContractDTO dto = new DetailEmployeeContractDTO();
        dto.setId(employeeContract.getId());
        dto.setEmploymentType(employeeContract.getEmploymentType());
        dto.setContractType(employeeContract.getContractType());
        dto.setContractLevel(employeeContract.getContractLevel());
        dto.setContractSchedule(employeeContract.getContractSchedule());
        dto.setStability(employeeContract.getStability());
        dto.setStartDate(employeeContract.getStartDate());
        dto.setEndDate(employeeContract.getEndDate());
        dto.setRal(employeeContract.getRal());
        dto.setNote(employeeContract.getNote());
        return dto;
    }

}

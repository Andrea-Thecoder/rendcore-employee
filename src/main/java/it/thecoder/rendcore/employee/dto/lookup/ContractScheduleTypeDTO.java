package it.thecoder.rendcore.employee.dto.lookup;

import it.thecoder.rendcore.employee.model.ContractScheduleType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public  class ContractScheduleTypeDTO  extends  LookupDTO{

    private Integer weeklyHours;
    private String shiftType;

    public static ContractScheduleTypeDTO of (ContractScheduleType contractScheduleType) {
        ContractScheduleTypeDTO dto = new ContractScheduleTypeDTO();
        dto.setCode(contractScheduleType.getCode());
        dto.setDescription(contractScheduleType.getDescription());
        dto.setWeeklyHours(contractScheduleType.getWeeklyHours());
        dto.setShiftType(contractScheduleType.getShiftType());
        return dto;
    }
}


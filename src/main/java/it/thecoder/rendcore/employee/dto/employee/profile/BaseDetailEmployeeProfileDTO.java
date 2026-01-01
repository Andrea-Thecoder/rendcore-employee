package it.thecoder.rendcore.employee.dto.employee.profile;

import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public sealed class BaseDetailEmployeeProfileDTO extends SummaryEmployeeProfileDTO permits DetailEmployeeProfileDTO {


    protected String email;
    protected EmployeeStatus status;

    public static BaseDetailEmployeeProfileDTO of(EmployeeProfile employeeProfile) {
        BaseDetailEmployeeProfileDTO dto = new BaseDetailEmployeeProfileDTO();
        dto.setId(employeeProfile.getId());
        dto.setFirstname(employeeProfile.getFirstname());
        dto.setLastname(employeeProfile.getLastname());
        dto.setEmployeeNumber(employeeProfile.getEmployeeNumber());
        dto.setEmail(employeeProfile.getEmail());
        dto.setStatus(employeeProfile.getPosition().getStatus());
        return dto;
    }

}

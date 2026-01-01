package it.thecoder.rendcore.employee.dto.employee.profile;

import it.thecoder.rendcore.employee.model.EmployeeProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public sealed class SummaryEmployeeProfileDTO permits BaseDetailEmployeeProfileDTO {
    protected UUID id;
    protected String firstname;
    protected String lastname;
    protected String employeeNumber;

    public static SummaryEmployeeProfileDTO of (EmployeeProfile employeeProfile) {
        SummaryEmployeeProfileDTO dto = new SummaryEmployeeProfileDTO();
        dto.setId(employeeProfile.getId());
        dto.setFirstname(employeeProfile.getFirstname());
        dto.setLastname(employeeProfile.getLastname());
        dto.setEmployeeNumber(employeeProfile.getEmployeeNumber());
        return dto;
    }

}

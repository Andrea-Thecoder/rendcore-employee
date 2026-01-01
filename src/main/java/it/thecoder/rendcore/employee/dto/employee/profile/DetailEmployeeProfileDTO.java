package it.thecoder.rendcore.employee.dto.employee.profile;

import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.position.DetailemployeePositionDTO;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public final class DetailEmployeeProfileDTO extends BaseDetailEmployeeProfileDTO {

    private String phoneNumber;
    private String fiscalCode;
    private LocalDate birthDate;

    private DetailEmployeeContractDTO contractDTO;
    private DetailemployeePositionDTO positionDTO;


    public static DetailEmployeeProfileDTO of (EmployeeProfile employeeProfile){
        DetailEmployeeProfileDTO dto = new DetailEmployeeProfileDTO();
        dto.setId(employeeProfile.getId());
        dto.setFirstname(employeeProfile.getFirstname());
        dto.setLastname(employeeProfile.getLastname());
        dto.setEmployeeNumber(employeeProfile.getEmployeeNumber());
        dto.setEmail(employeeProfile.getEmail());
        dto.setStatus(employeeProfile.getPosition().getStatus());
        dto.setBirthDate(employeeProfile.getBirthDate());
        dto.setFiscalCode(employeeProfile.getFiscalCode());
        dto.setPhoneNumber(employeeProfile.getPhoneNumber());
        return dto;
    }
}

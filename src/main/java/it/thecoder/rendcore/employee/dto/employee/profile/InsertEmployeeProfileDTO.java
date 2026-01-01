package it.thecoder.rendcore.employee.dto.employee.profile;

import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class InsertEmployeeProfileDTO {

    @NotBlank(message = "The firstname must be valorized.")
    private String firstname;

    @NotBlank(message = "The lastname must be valorized.")
    private String lastname;

    @NotBlank(message = "The fiscal code must be valorized.")
    @Size(min = 16, max = 16, message = "The fiscalCode must be exactly 16 characters long")
    @Pattern(regexp = "^[A-Za-z0-9]{16}$",message ="The fiscalCode must contain exactly 16 alphanumeric characters.")
    private String fiscalCode;

    @NotBlank(message = "The email must be valorized.")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Invalid email format."
    )
    private String email;

    @NotBlank(message = "The phone number must be valorized.")
    @Size(max = 15, message = "The phone number can not exceed 16 numeric characters.")
    private String phoneNumber;

    @NotNull(message = "The birth date must be valorized.")
    @PastOrPresent(message = "The birth date can not be a future date.")
    private LocalDate birthDate;

    @Valid
    private InsertEmployeePositionDTO employeePositionDTO;

    @Valid
    private InsertEmployeeContractDTO contractDTO;



    public EmployeeProfile toEntity(){
        EmployeeProfile ep = new EmployeeProfile();
        ep.setFiscalCode(this.fiscalCode);
        ep.setFirstname(this.firstname);
        ep.setLastname(this.lastname);
        ep.setEmail(this.email);
        ep.setPhoneNumber(this.phoneNumber);
        ep.setBirthDate(this.birthDate);
        return ep;
    }
}

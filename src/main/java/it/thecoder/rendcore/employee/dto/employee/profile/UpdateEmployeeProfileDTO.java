package it.thecoder.rendcore.employee.dto.employee.profile;

import it.thecoder.rendcore.employee.model.EmployeeProfile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class UpdateEmployeeProfileDTO {

    @NotBlank(message = "The email must be valorized.")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Invalid email format."
    )
    private String email;

    @NotBlank(message = "The phone number must be valorized.")
    @Size(max = 15, message = "The phone number can not exceed 16 numeric characters.")
    private String phoneNumber;


    public void toUpdate(EmployeeProfile employeeProfile){
        employeeProfile.setEmail(this.email);
        employeeProfile.setPhoneNumber(this.phoneNumber);
    }
}

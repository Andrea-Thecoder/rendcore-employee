package it.thecoder.rendcore.employee.dto.employee.position;

import it.thecoder.rendcore.employee.model.EmployeePosition;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class InsertEmployeePositionDTO {

    @NotNull(message = "Employee status must be valorized.")
    private EmployeeStatus status;

    private String note;

    public EmployeePosition toEntity(){
        EmployeePosition ep = new EmployeePosition();
        return this.toUpdate(ep);
    }

    public EmployeePosition toUpdate( EmployeePosition ep){
        ep.setStatus(status);
        ep.setNote(note);
        return ep;
    }


}

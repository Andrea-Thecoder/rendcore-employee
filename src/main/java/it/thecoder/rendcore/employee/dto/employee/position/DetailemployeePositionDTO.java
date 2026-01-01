package it.thecoder.rendcore.employee.dto.employee.position;

import it.thecoder.rendcore.employee.model.EmployeePosition;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class DetailemployeePositionDTO {

    private EmployeeStatus status;
    private String note;


    public static DetailemployeePositionDTO of(EmployeePosition employeePosition){
        return new DetailemployeePositionDTO(employeePosition.getStatus(),employeePosition.getNote());

    }

    public UUID getid() {
        return null;
    }
}

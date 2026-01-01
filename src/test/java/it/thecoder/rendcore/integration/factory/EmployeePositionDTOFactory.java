package it.thecoder.rendcore.integration.factory;

import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.employee.model.enumerator.EmployeeStatus;

public class EmployeePositionDTOFactory {

    public static InsertEmployeePositionDTO createInsertDto() {
        InsertEmployeePositionDTO dto = new InsertEmployeePositionDTO();
        dto.setStatus(EmployeeStatus.ACTIVE);
        dto.setNote("Employee position test");
        return dto;
    }

    public static InsertEmployeePositionDTO updateInsertDto() {
        InsertEmployeePositionDTO dto = new InsertEmployeePositionDTO();
        dto.setStatus(EmployeeStatus.SUSPENDED);
        dto.setNote("Employee position test updated");
        return dto;
    }


}

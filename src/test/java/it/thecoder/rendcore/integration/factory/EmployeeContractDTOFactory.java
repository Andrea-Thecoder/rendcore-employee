package it.thecoder.rendcore.integration.factory;

import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.model.enumerator.ContractStability;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeContractDTOFactory {

    public static InsertEmployeeContractDTO createInsertDto() {
        InsertEmployeeContractDTO dto = new InsertEmployeeContractDTO();
        dto.setEmploymentTypeId("STANDARD");
        dto.setContractTypeId("CCNL_METAL");
        dto.setContractLevelId("D1");
        dto.setContractScheduleId("FT40");
        dto.setStability(ContractStability.PERMANENT);
        dto.setStartDate(LocalDate.now());
        dto.setEndDate(LocalDate.now().plusYears(1));
        dto.setRal(BigDecimal.valueOf(30000));
        dto.setNote("Employee contract test");
        return dto;
    }

    public static List<InsertEmployeeContractDTO> createWrongInsertDtos() {
        List<InsertEmployeeContractDTO> list = new ArrayList<>();

        InsertEmployeeContractDTO dto1 = createInsertDto();
        dto1.setEmploymentTypeId(null);
        list.add(dto1);

        InsertEmployeeContractDTO dto2 = createInsertDto();
        dto2.setContractTypeId(null);
        list.add(dto2);


        InsertEmployeeContractDTO dto3 = createInsertDto();
        dto3.setContractLevelId(null);
        list.add(dto3);

        InsertEmployeeContractDTO dto4 = createInsertDto();
        dto4.setContractScheduleId(null);
        list.add(dto4);

        InsertEmployeeContractDTO dto5 = createInsertDto();
        dto5.setStability(null);
        list.add(dto5);

        InsertEmployeeContractDTO dto6 = createInsertDto();
        dto6.setStartDate(null);
        list.add(dto6);

        InsertEmployeeContractDTO dto7 = createInsertDto();
        dto7.setEndDate(LocalDate.now().minusDays(1));
        list.add(dto7);

        InsertEmployeeContractDTO dto8 = createInsertDto();
        dto8.setRal(BigDecimal.valueOf(-100));
        list.add(dto8);

        return list;
    }



}

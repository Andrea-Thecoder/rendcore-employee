package it.thecoder.rendcore.integration.factory;

import it.thecoder.rendcore.employee.dto.employee.profile.InsertEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.UpdateEmployeeProfileDTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeProfileDTOFactory {


    public static InsertEmployeeProfileDTO createInsertDto() {
        InsertEmployeeProfileDTO dto = new InsertEmployeeProfileDTO();
        dto.setFirstname("Mario");
        dto.setLastname("Rossi");
        dto.setFiscalCode("RSSMRA85M01H501Z");
        dto.setEmail("mario.rossi@test.it");
        dto.setPhoneNumber("3331234567");
        dto.setBirthDate(LocalDate.now().minusYears(30));

        dto.setEmployeePositionDTO(
                EmployeePositionDTOFactory.createInsertDto()
        );
        dto.setContractDTO(
                EmployeeContractDTOFactory.createInsertDto()
        );

        return dto;
    }

    public static UpdateEmployeeProfileDTO createUpdateDto() {
        UpdateEmployeeProfileDTO dto1 = new UpdateEmployeeProfileDTO();
        dto1.setEmail("john.doe@email.com");
        dto1.setPhoneNumber("3331234567");
       return dto1;

    }

    public static List<InsertEmployeeProfileDTO> createWrongInsertDtos() {
        List<InsertEmployeeProfileDTO> list = new ArrayList<>();

        InsertEmployeeProfileDTO dto1 = createInsertDto();
        dto1.setFirstname("");
        list.add(dto1);

        InsertEmployeeProfileDTO dto2 = createInsertDto();
        dto2.setLastname("");
        list.add(dto2);

        InsertEmployeeProfileDTO dto3 = createInsertDto();
        dto3.setFiscalCode(null);
        list.add(dto3);

        InsertEmployeeProfileDTO dto4 = createInsertDto();
        dto4.setFiscalCode("ABC123");
        list.add(dto4);

        InsertEmployeeProfileDTO dto5 = createInsertDto();
        dto5.setFiscalCode("!!!!!!!!!!!!!!!!!");
        list.add(dto5);

        InsertEmployeeProfileDTO dto6 = createInsertDto();
        dto6.setEmail("email-non-valida");
        list.add(dto6);

        InsertEmployeeProfileDTO dto7 = createInsertDto();
        dto7.setPhoneNumber("");
        list.add(dto7);

        InsertEmployeeProfileDTO dto8 = createInsertDto();
        dto8.setBirthDate(LocalDate.now().plusDays(1));
        list.add(dto8);

        InsertEmployeeProfileDTO dto9 = createInsertDto();
        dto9.setEmployeePositionDTO(null);
        list.add(dto9);

        InsertEmployeeProfileDTO dto10 = createInsertDto();
        dto10.setContractDTO(null);
        list.add(dto10);

        return list;
    }


    public static List<UpdateEmployeeProfileDTO> createWrongUpdateDtos() {
        return List.of(

                new UpdateEmployeeProfileDTO(
                        "",
                        "3331234567"
                ),

                new UpdateEmployeeProfileDTO(
                        "john.email.com",
                        "3331234567"
                ),

                new UpdateEmployeeProfileDTO(
                        "john.doe@email.com",
                        ""
                ),

                new UpdateEmployeeProfileDTO(
                        "john.doe@email.com",
                        "1234567890123456"
                )
        );
    }


}

package it.thecoder.rendcore.unit.resource;

import it.thecoder.rendcore.employee.api.ContractTypeResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contracttype.DetailContractTypeDTO;
import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.service.ContractTypeService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static it.thecoder.rendcore.unit.resource.TestConstants.ID_TEST_ERROR;
import static it.thecoder.rendcore.unit.resource.TestConstants.MESSAGE_TEST_ERROR;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
 class ContractTypeResourceTest {

    @InjectMocks
    ContractTypeResource contractTypeResource;

    @Mock
    ContractTypeService contractTypeService;


    @Test
    @Order(1)
     void findContractTypeTest(){
        SearchContractTypeRequest fakeRequest = new SearchContractTypeRequest();
        PagedResultDTO<DetailContractTypeDTO> fakeResult =  new PagedResultDTO<>();
        fakeResult.setPage(1);
        fakeResult.setPageSize(10);
        fakeResult.setTotalPages(1);

        when(contractTypeService.findContractType(fakeRequest)).thenReturn(fakeResult);

        var result =  contractTypeResource.findContractType(fakeRequest);

        assertNotNull(result);
        verify(contractTypeService, times(1)).findContractType(fakeRequest);
    }

    @Test
    @Order(2)
     void createContractTypeTest(){
        String fakeCode = "code";
        String message = "Contract Type Created";
        InsertContractTypeDTO fakeDTO = new InsertContractTypeDTO();
        fakeDTO.setCode(fakeCode);

        when(contractTypeService.createContractType(fakeDTO)).thenReturn(fakeCode);

        var result =  contractTypeResource.createContractType(fakeDTO);
        assertNotNull(result);
        assertEquals(fakeCode,result.getPayload(),ID_TEST_ERROR);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(contractTypeService, times(1)).createContractType(fakeDTO);

    }


    @Test
    @Order(3)
     void deleteContractTypeTest(){
        String fakeCode = "code";
        String message = "Contract Type deleted";

        doNothing().when(contractTypeService).deleteContractType(fakeCode);

        var result =  contractTypeResource.deleteContractType(fakeCode);

        assertNotNull(result);
        assertEquals(message,result.getMessage(),MESSAGE_TEST_ERROR);
        verify(contractTypeService, times(1)).deleteContractType(fakeCode);

    }
}

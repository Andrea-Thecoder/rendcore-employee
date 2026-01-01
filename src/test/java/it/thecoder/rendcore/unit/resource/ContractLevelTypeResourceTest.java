package it.thecoder.rendcore.unit.resource;


import it.thecoder.rendcore.employee.api.ContractLevelTypeResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractLevelRequest;
import it.thecoder.rendcore.employee.service.ContractLevelTypeService;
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
class ContractLevelTypeResourceTest {

    @InjectMocks
    ContractLevelTypeResource contractLevelTypeResource;

    @Mock
    ContractLevelTypeService contractLevelTypeService;

    @Test
    @Order(1)
    void findContractLevelTest() {

        SearchContractLevelRequest fakeRequest = new SearchContractLevelRequest();

        PagedResultDTO<DetailContractLevelTypeDTO> fakeResult = new PagedResultDTO<>();

        when(contractLevelTypeService.findContractLevelType(fakeRequest)).thenReturn(fakeResult);

        var result = contractLevelTypeResource.findContractLevel(fakeRequest);

        assertNotNull(result);
        verify(contractLevelTypeService, times(1)).findContractLevelType(fakeRequest);
    }

    @Test
    @Order(2)
    void createContractLevelTypeTest() {
        String fakeID = "code";
        String message = "Contract Level Type Created";
        InsertContractLevelTypeDTO fakeDTO = new InsertContractLevelTypeDTO();

        when(contractLevelTypeService.createContractLevelType(fakeDTO)).thenReturn(fakeID);

        var result = contractLevelTypeResource.createContractLevel(fakeDTO);

        assertNotNull(result);
        assertEquals(fakeID, result.getPayload(), ID_TEST_ERROR);
        assertEquals(message, result.getMessage(), MESSAGE_TEST_ERROR);
        verify(contractLevelTypeService, times(1)).createContractLevelType(fakeDTO);
    }

    @Test
    @Order(3)
    void updateContractLevelTypeTest() {
        String fakeID = "code";
        String message = "Contract Level Type updated";
        InsertContractLevelTypeDTO fakeDTO = new InsertContractLevelTypeDTO();

        when(contractLevelTypeService.updateContractLevelRal(fakeID, fakeDTO)).thenReturn(fakeID);

        var result = contractLevelTypeResource.updateContractLevelRal(fakeID, fakeDTO);

        assertNotNull(result);
        assertEquals(fakeID, result.getPayload(), ID_TEST_ERROR);
        assertEquals(message, result.getMessage(), MESSAGE_TEST_ERROR);
        verify(contractLevelTypeService, times(1)).updateContractLevelRal(fakeID, fakeDTO);

    }

    @Test
    @Order(4)
    void deleteContractLevelTypeTest() {
        String fakeID = "code";
        String message = "Contract Level Type deleted";

        doNothing().when(contractLevelTypeService).deleteContractLevelType(fakeID);

        var result = contractLevelTypeResource.deleteContractLevel(fakeID);

        assertNotNull(result);
        assertEquals(message, result.getMessage(), MESSAGE_TEST_ERROR);
        verify(contractLevelTypeService, times(1)).deleteContractLevelType(fakeID);
    }

}

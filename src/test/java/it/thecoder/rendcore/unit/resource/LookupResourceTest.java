package it.thecoder.rendcore.unit.resource;


import it.thecoder.rendcore.employee.api.LookupResource;
import it.thecoder.rendcore.employee.dto.lookup.ContractScheduleTypeDTO;
import it.thecoder.rendcore.employee.dto.lookup.LookupDTO;
import it.thecoder.rendcore.employee.service.LookupService;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
 class LookupResourceTest {

    @InjectMocks
    LookupResource lookupResource;

    @Mock
    LookupService  lookupService;


    @Test
    @Order(1)
     void findEmploymentTypeTest(){


        List<LookupDTO> fakeResult =  new ArrayList<>();

        when(lookupService.findEmploymentType()).thenReturn(fakeResult);

        var result =  lookupResource.findEmploymentType();

        assertNotNull(result);
        verify(lookupService, times(1)).findEmploymentType();

    }

    @Test
    @Order(2)
     void findContractScheduleTypeTest(){

        List<ContractScheduleTypeDTO> fakeResult =  new ArrayList<>();

        when(lookupService.findContractScheduleType()).thenReturn(fakeResult);

        var result =  lookupResource.findContractScheduleType();

        assertNotNull(result);
        verify(lookupService, times(1)).findContractScheduleType();

    }
}

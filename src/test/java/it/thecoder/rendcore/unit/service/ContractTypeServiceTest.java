package it.thecoder.rendcore.unit.service;

import io.ebean.ExpressionList;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contracttype.DetailContractTypeDTO;
import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.ContractType;
import it.thecoder.rendcore.employee.service.ContractTypeService;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ContractTypeServiceTest  extends AbstractMockServiceTest<ContractType> {

    @Spy
    @InjectMocks
    private ContractTypeService  contractTypeService;


    @BeforeEach
    void setUp() {
        lenient().when(db.beginTransaction()).thenReturn(transaction);
    }

    @Test
    @Order(1)
    void findContractLevelTypeTest() {
        SearchContractTypeRequest request = mock(SearchContractTypeRequest.class);
        baseQuery(ContractType.class);
        when(expressionList.findPagedList()).thenReturn(pagedList);

        PagedResultDTO<DetailContractTypeDTO> result = contractTypeService.findContractType(request);

        assertNotNull(result);
        verify(request).filterBuilder(expressionList);
        verify(request).pagination(any(ExpressionList.class), anyString());
        verify(expressionList).findPagedList();

    }

    @Test
    @Order(2)
    void createContractLevelTypeTest(){
        InsertContractTypeDTO fakeDTO = mock(InsertContractTypeDTO.class);
        ContractType fakeCT = mock(ContractType.class);
        String resultString = "resultString";
        when(fakeDTO.toEntity()).thenReturn(fakeCT);
        when(fakeCT.getCode()).thenReturn(resultString);
        String result =  contractTypeService.createContractType(fakeDTO);

        assertNotNull(result);
        assertEquals(fakeCT.getCode(), result);
        verify(fakeCT).insert(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(3)
    void createWrongContractLevelTypeTest(){
        InsertContractTypeDTO fakeDTO = mock(InsertContractTypeDTO.class);
        ContractType fakeCT = mock(ContractType.class);
        when(fakeDTO.toEntity()).thenReturn(fakeCT);

        doThrow(RuntimeException.class).when(fakeCT).insert(transaction);
        assertThrows(ServiceException.class,() ->  contractTypeService.createContractType(fakeDTO));
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(4)
    void deleteContractLevelTypeTest(){
        String code = "code";
        ContractType fakeCT = mock(ContractType.class);
        contractQuery(fakeCT);

        contractTypeService.deleteContractType(code);

        verify(fakeCT).delete(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(5)
    void deleteWrongContractLevelTypeTest(){
        String code = "code";
        contractQuery(null);
        assertThrows(NotFoundException.class,()-> contractTypeService.deleteContractType(code));
        verify(transaction, never()).commit();

    }



    private void contractQuery(ContractType fakeCT){
        Optional<ContractType> optional = fakeCT == null ? Optional.empty() : Optional.of(fakeCT);
        baseQuery(ContractType.class);
        when(expressionList.idEq(anyString())).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(optional);
    }




}

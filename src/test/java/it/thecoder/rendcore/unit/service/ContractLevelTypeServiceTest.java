package it.thecoder.rendcore.unit.service;


import io.ebean.ExpressionList;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractLevelRequest;
import it.thecoder.rendcore.employee.exception.ServiceException;
import it.thecoder.rendcore.employee.model.ContractLevelType;
import it.thecoder.rendcore.employee.service.ContractLevelTypeService;
import jakarta.ws.rs.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ContractLevelTypeServiceTest extends AbstractMockServiceTest<ContractLevelType> {

    @Spy
    @InjectMocks
    private ContractLevelTypeService contractLevelTypeService;

    @BeforeEach
    void setUp() {
        lenient().when(db.beginTransaction()).thenReturn(transaction);
    }

    @Test
    @Order(1)
    void findContractLevelTypeTest() {
        SearchContractLevelRequest request = mock(SearchContractLevelRequest.class);
        when(db.find(ContractLevelType.class)).thenReturn(query);
        when(query.setLabel(anyString())).thenReturn(query);
        when(query.where()).thenReturn(expressionList);

        when(expressionList.findPagedList()).thenReturn(pagedList);

        PagedResultDTO<DetailContractLevelTypeDTO> result = contractLevelTypeService.findContractLevelType(request);

        assertNotNull(result);
        verify(request).filterBuilder(expressionList);
        verify(request).pagination(any(ExpressionList.class), anyString());
        verify(expressionList).findPagedList();

    }

    @Test
    @Order(2)
    void createContractLevelTypeTest(){
        InsertContractLevelTypeDTO fakeDTO = mock(InsertContractLevelTypeDTO.class);
        ContractLevelType fakeCLT = mock(ContractLevelType.class);
        String resultString = "resultString";
        when(fakeDTO.toEntity()).thenReturn(fakeCLT);
        when(fakeCLT.getCode()).thenReturn(resultString);
        String result =  contractLevelTypeService.createContractLevelType(fakeDTO);

        assertNotNull(result);
        assertEquals(fakeCLT.getCode(), result);
        verify(fakeCLT).insert(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(3)
    void createWrongContractLevelTypeTest(){
        InsertContractLevelTypeDTO fakeDTO = mock(InsertContractLevelTypeDTO.class);
        ContractLevelType fakeCLT = mock(ContractLevelType.class);
        when(fakeDTO.toEntity()).thenReturn(fakeCLT);

        doThrow(RuntimeException.class).when(fakeCLT).insert(transaction);
        assertThrows(ServiceException.class,() ->  contractLevelTypeService.createContractLevelType(fakeDTO));
        verify(transaction, never()).commit();
        verify(transaction).close();
    }

    @Test
    @Order(4)
    void updateContractLevelTypeTest(){
        String code = "code";
        InsertContractLevelTypeDTO fakeDTO = mock(InsertContractLevelTypeDTO.class);
        ContractLevelType fakeCLT = mock(ContractLevelType.class);
        when(fakeDTO.getMaxRal()).thenReturn(BigDecimal.valueOf(1700));
        when(fakeCLT.getMinRal()).thenReturn(BigDecimal.valueOf(800));
        doNothing().when(fakeDTO).toUpdate(fakeCLT);
        when(fakeCLT.getCode()).thenReturn(code);
        contractQuery(fakeCLT);

        String result = contractLevelTypeService.updateContractLevelRal(code,fakeDTO);

        assertNotNull(result);
        assertEquals(fakeCLT.getCode(), result);
        verify(fakeCLT).save(transaction);
        verify(transaction).commit();
        verify(transaction).close();

    }

    @Test
    @Order(5)
    void updateWrongContractLevelTypeTest(){
        String code = "code";
        InsertContractLevelTypeDTO fakeDTO = mock(InsertContractLevelTypeDTO.class);
        contractQuery(null);
        assertThrows(NotFoundException.class,()-> contractLevelTypeService.updateContractLevelRal(code,fakeDTO));
        verify(transaction, never()).commit();

    }

    @Test
    @Order(6)
    void deleteContractLevelTypeTest(){
        String code = "code";
        ContractLevelType fakeCLT = mock(ContractLevelType.class);
        contractQuery(fakeCLT);

        contractLevelTypeService.deleteContractLevelType(code);

        verify(fakeCLT).delete(transaction);
        verify(transaction).commit();
        verify(transaction).close();
    }

    @Test
    @Order(7)
    void deleteWrongContractLevelTypeTest(){
        String code = "code";
        contractQuery(null);
        assertThrows(NotFoundException.class,()-> contractLevelTypeService.deleteContractLevelType(code));
        verify(transaction, never()).commit();

    }



    private void contractQuery(ContractLevelType fakeCLT){
        Optional<ContractLevelType> optional = fakeCLT == null ? Optional.empty() : Optional.of(fakeCLT);
        baseQuery(ContractLevelType.class);
        when(expressionList.idEq(anyString())).thenReturn(expressionList);
        when(expressionList.findOneOrEmpty()).thenReturn(optional);
    }









}

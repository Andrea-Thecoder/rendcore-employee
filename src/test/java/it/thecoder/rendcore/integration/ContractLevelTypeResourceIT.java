package it.thecoder.rendcore.integration;

import io.ebean.DB;
import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.api.ContractLevelTypeResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.InsertContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.model.ContractLevelType;
import it.thecoder.rendcore.integration.factory.ContractLevelTypeDTOFactory;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
@TestHTTPEndpoint(ContractLevelTypeResource.class)
@Slf4j
@TestSecurity(user = "test")

 class ContractLevelTypeResourceIT extends AbstractBaseIntegrationTest {

    private static final String CODE_NAME = "CLT_TEST";
    private static final String SQL_SETUP = String.format( "DELETE FROM contract_level_type WHERE code = '%s'",CODE_NAME);

    @BeforeEach
    void setup(){
        DB.sqlUpdate(SQL_SETUP).execute();
    }
    @Test
    @Order(1)
    void findContractLevelTest() {
        Response response;
        response = given()
                .when()
                .get()
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        PagedResultDTO<DetailContractLevelTypeDTO> result =
                response.as(new TypeRef<>() {
                });

        assertNotNull(result);
        assertNotNull(result.getList());
        assertTrue(result.getTotalRows() >= 0);
    }

    @Test
    @Order(2)
    void findContractLevelWithFilterTest() {
        SearchContractTypeRequest request = new SearchContractTypeRequest();
        request.setPage(5);
        request.setSize(10);
        request.setDescending(true);
        Response response;
        response = given()
                .queryParam("page", request.getPage())
                .queryParam("size", request.getSize())
                .queryParam("descending", request.isDescending())
                .when()
                .get()
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        PagedResultDTO<DetailContractLevelTypeDTO> result =
                response.as(new TypeRef<>() {
                });

        assertNotNull(result);
        assertNotNull(result.getList());
        assertEquals(request.getPage(), result.getPage());
        assertEquals(request.getSize(), result.getPageSize());
        assertTrue(result.getList().size() <= request.getSize());

    }

    @Test
    @Order(3)
    void createContractLevelTest() {
        InsertContractLevelTypeDTO dto = ContractLevelTypeDTOFactory.createInsertDto();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post()
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<String> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);
        assertNotNull(result.getPayload());
        assertEquals("CLT_TEST", result.getPayload());
    }

    @ParameterizedTest
    @MethodSource("invalidInsertDtos")
    @Order(4)
    void createContractLevelFailTest(InsertContractLevelTypeDTO dto) {
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post()
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertNotEquals(200, statusCode, "Expected status code not equals 200");

    }

    @Test
    @Order(5)
    void updateContractLevelTest() {
        InsertContractLevelTypeDTO dto = ContractLevelTypeDTOFactory.createInsertDto();
        createContractLevel();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .pathParam("code", CODE_NAME)
                .body(dto)
                .when()
                .put("/{code}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<String> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);
        assertNotNull(result.getPayload());
        assertEquals("CLT_TEST", result.getPayload());
    }

    @Test
    @Order(6)
    void updateContractLevelFailTest() {
        createContractLevel();
        InsertContractLevelTypeDTO dto = ContractLevelTypeDTOFactory.createInsertDto();
        dto.setMaxRal(BigDecimal.valueOf(0));
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .pathParam("code", CODE_NAME)
                .body(dto)
                .when()
                .put("/{code}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertNotEquals(200, statusCode, "Expected status code not equals 200");
    }

    @Test
    @Order(7)
    void deleteContractLevelTest() {
        InsertContractLevelTypeDTO dto = ContractLevelTypeDTOFactory.createInsertDto();
        createContractLevel();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .pathParam("code", CODE_NAME)
                .body(dto)
                .when()
                .delete("/{code}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        boolean exists = DB.find(ContractLevelType.class)
                .where()
                .eq("code", CODE_NAME)
                .exists();

        assertFalse(exists, "Contract level should not exist anymore");
    }


    static Stream<InsertContractLevelTypeDTO> invalidInsertDtos() {
        return ContractLevelTypeDTOFactory
                .createWrongInsertDtos()
                .stream();
    }


    private void createContractLevel() {
        InsertContractLevelTypeDTO dto = ContractLevelTypeDTOFactory.createInsertDto();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post()
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
    }

}

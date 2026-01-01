package it.thecoder.rendcore.integration;

import io.ebean.DB;
import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.api.ContractTypeResource;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.contracttype.DetailContractTypeDTO;
import it.thecoder.rendcore.employee.dto.contracttype.InsertContractTypeDTO;
import it.thecoder.rendcore.employee.dto.search.SearchContractTypeRequest;
import it.thecoder.rendcore.employee.model.ContractType;
import it.thecoder.rendcore.integration.factory.ContractTypeDTOFactory;
import it.thecoder.rendcore.integration.utils.TestConstants;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
@TestHTTPEndpoint(ContractTypeResource.class)
@Slf4j
@TestSecurity(user = "test")
 class ContractTypeResourceIT  extends AbstractBaseIntegrationTest {


    @BeforeEach
    void setup(){
        DB.sqlUpdate(
                "DELETE FROM contract_type WHERE code = 'CT_TEST'"
        ).execute();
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

        PagedResultDTO<DetailContractTypeDTO> result =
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

        PagedResultDTO<DetailContractTypeDTO> result =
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
        InsertContractTypeDTO dto = ContractTypeDTOFactory.createInsertDto();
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
        assertEquals(TestConstants.CODE_NAME, result.getPayload());
    }

    @ParameterizedTest
    @MethodSource("invalidInsertDtos")
    @Order(4)
    void createContractLevelFailTest(InsertContractTypeDTO dto) {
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
    void deleteContractLevelTest() {
        createContractLevel();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .pathParam("code", TestConstants.CODE_NAME)
                .when()
                .delete("/{code}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        boolean exists = DB.find(ContractType.class)
                .where()
                .eq("code", TestConstants.CODE_NAME)
                .exists();

        assertFalse(exists, "Contract level should not exist anymore");
    }


    static Stream<InsertContractTypeDTO> invalidInsertDtos() {
        return ContractTypeDTOFactory
                .createWrongInsertDtos()
                .stream();
    }


    private void createContractLevel() {
        InsertContractTypeDTO dto = ContractTypeDTOFactory.createInsertDto();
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

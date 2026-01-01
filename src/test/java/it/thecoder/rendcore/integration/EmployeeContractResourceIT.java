package it.thecoder.rendcore.integration;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.contractleveltype.DetailContractLevelTypeDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.DetailEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeContractRequest;
import it.thecoder.rendcore.employee.model.EmployeeContract;
import it.thecoder.rendcore.integration.factory.EmployeeContractDTOFactory;
import it.thecoder.rendcore.integration.utils.ApiPaths;
import it.thecoder.rendcore.integration.utils.TestUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.UUID;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static it.thecoder.rendcore.integration.utils.TestUtils.createContract;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
@Slf4j
@TestSecurity(user = "test")
 class EmployeeContractResourceIT extends AbstractBaseIntegrationTest {

    public  UUID employeeId = UUID.randomUUID();

    @BeforeEach
    void setup() {
        employeeId = TestUtils.createEmployee();
    }

    @Test
    @Order(1)
    void findEmployeeContractTest() {
        Response response;
        response = given()
                .pathParam("employee_id", employeeId.toString())
                .when()
                .get(ApiPaths.EMPLOYEE_CONTRACT_PATH + "/{employee_id}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        PagedResultDTO<DetailEmployeeContractDTO> result =
                response.as(new TypeRef<>() {
                });

        assertNotNull(result);
        assertNotNull(result.getList());
        assertTrue(result.getTotalRows() >= 0);
    }

    @Test
    @Order(2)
    void findEmployeeContractWithFiltersTest() {
        SearchEmployeeContractRequest request = new SearchEmployeeContractRequest();
        request.setPage(5);
        request.setSize(10);
        request.setDescending(true);
        Response response;
        response = given()
                .pathParam("employee_id", employeeId.toString())
                .queryParam("page", request.getPage())
                .queryParam("size", request.getSize())
                .queryParam("descending", request.isDescending())
                .when()
                .get(ApiPaths.EMPLOYEE_CONTRACT_PATH + "/{employee_id}")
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
    void createEmployeeContractTest() {
        InsertEmployeeContractDTO dto = EmployeeContractDTOFactory.createInsertDto();
        Response response;
        response = given()
                .pathParam("employee_id", employeeId.toString())
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post(ApiPaths.EMPLOYEE_CONTRACT_PATH + "/{employee_id}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<UUID> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);
        assertNotNull(result.getPayload());
    }

    @ParameterizedTest
    @MethodSource("invalidInsertDtos")
    @Order(4)
    void createEmployeeContractFailTest(InsertEmployeeContractDTO dto) {
        Response response;
        response = given()
                .pathParam("employee_id", employeeId.toString())
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post(ApiPaths.EMPLOYEE_CONTRACT_PATH + "/{employee_id}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertNotEquals(200, statusCode, "Expected status code not equal at 200");
    }

    @Test
    @Order(5)
    void deleteEmployeeContractTest() {
        UUID contractId = createContract(employeeId);
        Response response;
        response = given()
                .pathParam("employee_id", employeeId.toString())
                .pathParam("id", contractId)
                .when()
                .delete(ApiPaths.EMPLOYEE_CONTRACT_PATH + "/{employee_id}/{id}")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        SimpleResultDTO<Void> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);

        boolean exist = TestUtils.exists(EmployeeContract.class, contractId);
        assertFalse(exist, "Employee Contract should not exist anymore");
    }


    static Stream<InsertEmployeeContractDTO> invalidInsertDtos() {
        return EmployeeContractDTOFactory
                .createWrongInsertDtos()
                .stream();
    }




}

package it.thecoder.rendcore.integration;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.position.InsertEmployeePositionDTO;
import it.thecoder.rendcore.integration.factory.EmployeePositionDTOFactory;
import it.thecoder.rendcore.integration.utils.ApiPaths;
import it.thecoder.rendcore.integration.utils.TestUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@QuarkusTest
@Slf4j
@TestSecurity(user = "test")
 class EmployeePositionResourceIT extends AbstractBaseIntegrationTest {

    @Test
    @Order(1)
    void updateEmployeePosition(){
        UUID employeeId = TestUtils.createEmployee();
        InsertEmployeePositionDTO dto = EmployeePositionDTOFactory.updateInsertDto();
        Response response;
        response = given()
                .pathParam("employee_id", employeeId)
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .put(ApiPaths.EMPLOYEE_POSITION_PATH + "/{employee_id}")
                .then()
                .extract()
                .response();

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<Void> result =  response.as(new TypeRef<>() {});

        assertNotNull(result);
        assertNotNull(result.getMessage());
    }
}

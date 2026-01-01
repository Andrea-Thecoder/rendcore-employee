package it.thecoder.rendcore.integration;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.dto.employee.profile.SummaryEmployeeProfileDTO;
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

 class EmployeeIntegrationResourceIT extends AbstractBaseIntegrationTest {

    @Test
    @Order(1)
    void getEmployeeProfileTest() {
        UUID employeeId = TestUtils.createEmployee();
        Response response;
        response = given()
                .pathParam("id", employeeId)
                .when()
                .get(ApiPaths.EMPLOYEE_INTEGRATION_PATH + "/{id}")
                .then()
                .extract()
                .response();

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SummaryEmployeeProfileDTO result =  response.as(new TypeRef<>() {});

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals(employeeId, result.getId());
    }

}

package it.thecoder.rendcore.integration;

import io.quarkus.test.common.http.TestHTTPEndpoint;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.api.LookupResource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@QuarkusTest
@TestHTTPEndpoint(LookupResource.class)
@Slf4j
@TestSecurity(user="test")
 class LookupResourceIT  extends AbstractBaseIntegrationTest{

    @Test
    @Order(1)
    void findEmploymentTypeTest() {

        Response response;
        response = given()
                .when()
                .get("employment-type")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        List<?> result = response.as(new TypeRef<>() {});
        assertNotNull(result);

    }

    @Test
    @Order(2)
    void findContractScheduleType() {

        Response response;
        response = given()
                .when()
                .get("contract-schedule-type")
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        List<?> result = response.as(new TypeRef<>() {});
        assertNotNull(result);

    }

}

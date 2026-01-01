package it.thecoder.rendcore.integration.utils;

import io.ebean.DB;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.contract.InsertEmployeeContractDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.InsertEmployeeProfileDTO;
import it.thecoder.rendcore.integration.factory.EmployeeContractDTOFactory;
import it.thecoder.rendcore.integration.factory.EmployeeProfileDTOFactory;

import java.util.UUID;

import static io.restassured.RestAssured.given;
import static it.thecoder.rendcore.integration.utils.ApiPaths.EMPLOYEE_PROFILE_PATH;
import static org.junit.jupiter.api.Assertions.assertEquals;

public final class TestUtils {

    public static <T> boolean exists(
            Class<T> entityClass,
            String field,
            Object value
    ) {
        return DB.find(entityClass)
                .where()
                .eq(field, value)
                .exists();
    }

    public static <T> boolean exists(
            Class<T> entityClass,
            Object value
    ) {
        return DB.find(entityClass)
                .where()
                .idEq(value)
                .exists();
    }

    public static  UUID createEmployee(){
        InsertEmployeeProfileDTO dto = EmployeeProfileDTOFactory.createInsertDto();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post(EMPLOYEE_PROFILE_PATH)
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        SimpleResultDTO<UUID> result = response.as(new TypeRef<>() {});
        return result.getPayload();
    }


    public static UUID createContract(UUID  employeeId) {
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
        return result.getPayload();
    }
}

package it.thecoder.rendcore.integration;


import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import it.thecoder.rendcore.employee.dto.PagedResultDTO;
import it.thecoder.rendcore.employee.dto.SimpleResultDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.BaseDetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.DetailEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.InsertEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.employee.profile.UpdateEmployeeProfileDTO;
import it.thecoder.rendcore.employee.dto.search.SearchEmployeeProfileRequest;
import it.thecoder.rendcore.employee.model.EmployeeProfile;
import it.thecoder.rendcore.integration.factory.EmployeeProfileDTOFactory;
import it.thecoder.rendcore.integration.utils.ApiPaths;
import it.thecoder.rendcore.integration.utils.TestUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.UUID;
import java.util.stream.Stream;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
@Slf4j
@TestSecurity(user = "test")
 class EmployeeProfileResourceIT extends AbstractBaseIntegrationTest {

    public UUID employeeId;


    @Test
    @Order(1)
    void findEmployeeProfileTest() {
        employeeId = TestUtils.createEmployee();
        Response response;
        response = given()
                .when()
                .get(ApiPaths.EMPLOYEE_PROFILE_PATH)
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        PagedResultDTO<BaseDetailEmployeeProfileDTO> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);
        assertNotNull(result.getList());
        assertTrue(result.getTotalRows() >= 0);
        assertNotNull(result.getList().getFirst());

    }

    @Test
    @Order(2)
    void findEmployeeProfileWithFilterTest() {
        SearchEmployeeProfileRequest request = new SearchEmployeeProfileRequest();
        request.setPage(5);
        request.setSize(10);
        request.setDescending(true);
        Response response;
        response = given()
                .queryParam("page", request.getPage())
                .queryParam("size", request.getSize())
                .queryParam("descending", request.isDescending())
                .when()
                .get(ApiPaths.EMPLOYEE_PROFILE_PATH)
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");
        PagedResultDTO<BaseDetailEmployeeProfileDTO> result = response.as(new TypeRef<>() {
        });

        assertNotNull(result);
        assertNotNull(result.getList());
        assertEquals(request.getPage(), result.getPage());
        assertEquals(request.getSize(), result.getPageSize());
        assertTrue(result.getList().size() <= request.getSize());

    }

    @Test
    @Order(3)
    void createEmployeeProfileTest() {
        InsertEmployeeProfileDTO dto = EmployeeProfileDTOFactory.createInsertDto();
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post(ApiPaths.EMPLOYEE_PROFILE_PATH)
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
    void createEmployeeProfileFailTest(InsertEmployeeProfileDTO dto) {
        Response response;
        response = given()
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .post(ApiPaths.EMPLOYEE_PROFILE_PATH)
                .then()
                .extract()
                .response();
        int statusCode = response.getStatusCode();
        assertNotEquals(200, statusCode, "Expected status code not equal at 200");

    }

    @Test
    @Order(5)
    void updateEmployeeProfileTest() {
        employeeId = TestUtils.createEmployee();
        UpdateEmployeeProfileDTO dto = EmployeeProfileDTOFactory.createUpdateDto();
        Response response;
        response = given()
                .pathParam("id", employeeId)
                .contentType(ContentType.JSON)
                .body(dto)
                .when()
                .put(ApiPaths.EMPLOYEE_PROFILE_PATH + "/{id}")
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

    @Test
    @Order(6)
    void updateEmployeeProfileFailTest() {
        employeeId = TestUtils.createEmployee();
        EmployeeProfileDTOFactory.createWrongUpdateDtos().forEach(
                dto -> {
                    Response response;
                    response = given()
                            .pathParam("id", employeeId)
                            .contentType(ContentType.JSON)
                            .body(dto)
                            .when()
                            .put(ApiPaths.EMPLOYEE_PROFILE_PATH + "/{id}")
                            .then()
                            .extract()
                            .response();
                    int statusCode = response.getStatusCode();
                    assertNotEquals(200, statusCode, "Expected status code not equal at 200");
                });
    }

    @Test
    @Order(7)
    void archiveEmployeeProfileTest() {
        employeeId = TestUtils.createEmployee();
        Response response;
        response = given()
                .pathParam("id", employeeId)
                .when()
                .delete(ApiPaths.EMPLOYEE_PROFILE_PATH + "/{id}/archive")
                .then()
                .extract()
                .response();

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<Void> result = response.as(new TypeRef<>() {
        });
        assertNotNull(result);
        assertNotNull(result.getMessage());
        boolean exist =  TestUtils.exists(EmployeeProfile.class,employeeId);
        assertTrue(exist,"Employee Profile must exist.");
    }

    @Test
    @Order(8)
    void deleteEmployeeProfileTest() {
        employeeId = TestUtils.createEmployee();
        Response response;
        response = given()
                .pathParam("id", employeeId)
                .when()
                .delete(ApiPaths.EMPLOYEE_PROFILE_PATH + "/{id}")
                .then()
                .extract()
                .response();

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        SimpleResultDTO<Void> result = response.as(new TypeRef<>() {
        });
        assertNotNull(result);
        assertNotNull(result.getMessage());
        boolean exist =  TestUtils.exists(EmployeeProfile.class,employeeId);
        assertTrue(exist,"Employee Profile must exist.");
    }

    @Test
    @Order(9)
    void getEmployeeProfileTest() {
        employeeId = TestUtils.createEmployee();
        Response response;
        response = given()
                .pathParam("id", employeeId)
                .when()
                .get(ApiPaths.EMPLOYEE_PROFILE_PATH + "/{id}")
                .then()
                .extract()
                .response();

        int statusCode = response.getStatusCode();
        assertEquals(200, statusCode, "Expected status code 200");

        DetailEmployeeProfileDTO result =  response.as(new TypeRef<>() {});

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals(employeeId, result.getId());
    }


    static Stream<InsertEmployeeProfileDTO> invalidInsertDtos() {
        return EmployeeProfileDTOFactory.createWrongInsertDtos().stream();
    }

}

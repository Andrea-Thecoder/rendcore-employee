package it.thecoder.rendcore.integration;

import io.ebean.DB;
import org.junit.jupiter.api.BeforeEach;

public abstract class AbstractBaseIntegrationTest {

    @BeforeEach
    void setUp() {
        DB.sqlUpdate("DELETE FROM employment_contract").execute();
        DB.sqlUpdate("DELETE FROM employee_position").execute();
        DB.sqlUpdate("DELETE FROM employee_profile").execute();

    }
}

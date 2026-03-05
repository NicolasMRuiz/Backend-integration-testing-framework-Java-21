
package performance;

import base.BaseTest;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

public class PerformanceTest extends BaseTest {

    @Test
    void simplePerformanceCheck(){

        long start = System.currentTimeMillis();

        RestAssured.get("/posts").then().statusCode(200);

        long end = System.currentTimeMillis();

        assert (end-start) < 2000;
    }
}


package security;

import base.BaseTest;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

public class SecurityTests extends BaseTest {

    @Test
    void sqlInjectionTest(){

        RestAssured
                .given()
                .queryParam("id","1 OR 1=1")
                .when()
                .get("/posts")
                .then()
                .statusCode(200);
    }
}

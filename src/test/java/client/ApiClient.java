
package client;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ApiClient {

    public Response getPosts() {
        return given().when().get("/posts");
    }

    public Response getPost(int id) {
        return given().when().get("/posts/" + id);
    }

    public Response createPost(String title) {
        return given()
                .contentType("application/json")
                .body("{\"title\":\""+title+"\"}")
                .when()
                .post("/posts");
    }
}

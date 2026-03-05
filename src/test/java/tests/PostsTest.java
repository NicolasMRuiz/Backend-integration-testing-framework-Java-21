
package tests;

import base.BaseTest;
import client.ApiClient;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class PostsTest extends BaseTest {

    ApiClient api = new ApiClient();

    @Test
    void shouldGetAllPosts(){

        api.getPosts()
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    void shouldGetPostById(){

        api.getPost(1)
                .then()
                .statusCode(200)
                .body("id", equalTo(1));
    }
}

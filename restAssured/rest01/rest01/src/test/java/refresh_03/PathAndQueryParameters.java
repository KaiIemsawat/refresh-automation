package refresh_03;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PathAndQueryParameters {

    @Test
    void testQueryAndPathParameters() {
        given() // provide prerequisite
                .pathParam("myPath", "users")
                .queryParam("page", 2)
                .queryParam("id", 5)
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("https://reqres.in/api/{myPath}")
                .then()
                .statusCode(200)
                .log().all();
    }
}

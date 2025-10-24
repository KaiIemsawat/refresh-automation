package refresh_05;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Authentications {
    @Test
    void testBasicAuthentication() {
        given()
                .auth().basic("postman", "password")
                .when()
                .get("https://postman-echo.com/basic-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();
    }

    @Test
    void testDigestAuthentication() {
        given()
                .auth().digest("postman", "password")
                .when()
                .get("https://postman-echo.com/digest-auth")
                .then()
                .statusCode(200)
                .body("authenticated", equalTo(true))
                .log().all();
    }

    @Test
    void testBearerTokenAuthentication() {
// Not secret allow to push
        //        String bearerToken = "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";

        given()
                .header("Authorization", "Bearer " + bearerToken)
                .when()
                .get("https://api.github.com/user/repos")
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    void testApiKeyAuthentication() {
        given()
                .queryParam("appid", "a069ebdc81188c2270aa4404d010265f")
                .when()
                .get("http://api.openweathermap.org/geo/1.0/direct?q=arlington&limit=10")
                .then()
                .statusCode(200)
                .log().all();
    }
}

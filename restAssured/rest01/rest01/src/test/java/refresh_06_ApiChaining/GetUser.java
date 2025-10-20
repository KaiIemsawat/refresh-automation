package refresh_06_ApiChaining;

import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUser {
    String bearerToken = "aff403522dfbafab43b9a57cf384f97a00ea93453f4870bbae73a75b5afacc71"; // from https://gorest.co.in/my-account/access-tokens

    @Test
    void getUsers() {
        given()
                .header("Authorization", "Bearer " + bearerToken)
                .when()
                .get("https://gorest.co.in/public/v2/users")
                .then()
                .statusCode(200)
                .log()
                .all();
    }

    @Test
    void getUser(ITestContext context) {
//        int id = (Integer) context.getAttribute("user_id"); // Comes from 'CreateUser'

        int id = (Integer) context.getSuite().getAttribute("user_id"); // Comes from 'CreateUser'


        given()
                .header("Authorization", "Bearer " + bearerToken)
                .pathParams("id", id)
                .when()
                .get("https://gorest.co.in/public/v2/users/{id}")
                .then()
                .statusCode(200)
                .log()
                .all();
    }
}

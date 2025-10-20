package refresh_06_ApiChaining;

import com.github.javafaker.Faker;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateUser {

    String bearerToken = "aff403522dfbafab43b9a57cf384f97a00ea93453f4870bbae73a75b5afacc71"; // from https://gorest.co.in/my-account/access-tokens


    @Test
    void updateUser(ITestContext context) {
        Faker faker = new Faker();
        JSONObject data = new JSONObject();

//        int id = (Integer) context.getAttribute("user_id"); // Comes from 'CreateUser'
        int id = (Integer) context.getSuite().getAttribute("user_id"); // Comes from 'CreateUser'

        data.put("name", faker.name().fullName());
        data.put("gender", "male");
        data.put("email", faker.internet().emailAddress());
        data.put("status", "active");

        given()
                .header("Authorization", "Bearer " + bearerToken)
                .contentType("application/json")
                .pathParams("id", id)
                .body(data.toString())
                .when()
                .put("https://gorest.co.in/public/v2/users/{id}")
                .then()
                .statusCode(200)
                .log()
                .all();
    }
}

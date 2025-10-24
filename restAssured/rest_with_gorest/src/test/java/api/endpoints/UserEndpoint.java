package api.endpoints;

import api.payload.User;
import api.utilities.BearerToken;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndpoint {

    public static Response createUser(User userPayload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Authorization", "Bearer " + BearerToken.getToken())
                .body(userPayload)
                .when()
                .post(Routes.post_url);
        return response;
    }

    public static Response getUser(int userId) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Authorization", "Bearer " + BearerToken.getToken())
                .pathParams("user_id", userId)
                .when()
                .get(Routes.get_url);
        return response;
    }

    public static Response updateUser(int userId, User userPayload) {
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("Authorization", "Bearer " + BearerToken.getToken())
                .pathParams("user_id", userId)
                .body(userPayload)
                .when()
                .put(Routes.update_url);
        return response;
    }
}

package refresh_01;

import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class HttpRequests {

    /*
    * Using https://reqres.in/
    * api key .header("x-api-key", "reqres-free-v1")
    * */

    int id;

    @Test(priority = 1)
    void getUser() {
        given()
                .when().get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200)
                .body("page", equalTo(2))
                .log().all();
    }

    @Test(priority = 2)
    void createUser() {
        HashMap<String, String> data = new HashMap<>();
        data.put("name", "Zukkii");
        data.put("job", "Super Model");

        id = given()
                .contentType("application/json")
                .header("x-api-key", "reqres-free-v1")
                .body(data)
                .when().post("https://reqres.in/api/users")
                .jsonPath()
                .getInt("id");
    }

    @Test(priority = 3, dependsOnMethods = "createUser")
    void updateUserById() {
        HashMap<String, String> data = new HashMap<>();
        data.put("name", "Titann");
        data.put("job", "Big Boss");

        given()
                .contentType("application/json")
                .header("x-api-key", "reqres-free-v1")
                .body(data)
                .when().put("https://reqres.in/api/users/" + id)
                .then()
                .statusCode(200)
                .log().all();
    }

    @Test(priority = 4, dependsOnMethods = "updateUserById")
    void deleteUser() {
        given()
                .header("x-api-key", "reqres-free-v1")
                .when().delete("https://reqres.in/api/users/" + id)
                .then()
                .statusCode(204)
                .log().all();
    }
}

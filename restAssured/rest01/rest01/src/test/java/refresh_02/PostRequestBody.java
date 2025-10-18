package refresh_02;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostRequestBody {
    /*
     * DIFFERENT WAYS TO CREATE 'POST' REQUEST BODY
     * 1 - Post request body using Hashmap
     * 2 - Post request body creation using Org.JSON
     * 3 - Post request body creation using Pojo class
     * 4 - Post request using external json file data
     */

    /*
     * ----- BEFORE USING THIS CLASS -----
     * make sure run 'npm run json-student-demo' from 'jsonfiles' directory
     */

    String id;

    @Test(priority = 1)
    public void testPostUsingJsonFile() throws FileNotFoundException {

        // Using External Json file
        // To get the file
        File file = new File("./src/test/java/refresh_02/body.json");

        // To read the file
        FileReader fileReader = new FileReader(file);

        // JSONTokener takes a raw JSON string as input and breaks it down into individual tokens
        // (like strings, numbers, booleans, null, and structural characters such as brackets and braces).
        JSONTokener jsonTokener = new JSONTokener(fileReader);

        // Convert to json format
        JSONObject data = new JSONObject(jsonTokener);

        id = given()
                .contentType("application/json")
                .body(data) // for Hashmap and Pojo method
                .when().post("http://localhost:3000/students")
                .jsonPath().get("id");
    }

    @Test(priority = 2)
    public void getAllStudents() {
        given()
                .when().get("http://localhost:3000/students/")
                .then()
                .log().all();
    }

    @Test(priority = 3,dependsOnMethods = "testPostUsingJsonFile" )
    public void getCreatedStudent() {
        given()
                .when().get("http://localhost:3000/students/" + id)
                .then()
                .log().all();
    }

    @Test(priority = 4, dependsOnMethods = "testPostUsingJsonFile")
    void deleteTesting() {
        System.out.println(id);
        given()
                .when().delete("http://localhost:3000/students/" + id)
                .then()
                .statusCode(200);
    }

}

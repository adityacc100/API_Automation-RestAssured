package httpRequests;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.*;

import java.util.Map;

public class ResponseValidationDemo {

    public static void main(String[] args) {

        // Base URI
        RestAssured.baseURI = "https://reqres.in";

        // Step 1: Send GET Request
        Response response = given()
            .basePath("/api/users")
            .queryParam("page", 2)
        .when()
            .get();

        // Print response
        System.out.println("Response:\n" + response.getBody().asPrettyString());

        // Step 2: Validate Status Code
        assertEquals(response.getStatusCode(), 200, "Expected status code 200");

        // Step 3: Validate response using jsonPath
        String email = response.jsonPath().getString("data[3].email");
        int id = response.jsonPath().getInt("data[3].id");
        assertEquals(email, "byron.fields@reqres.in", "Email mismatch");
        assertTrue(id > 0, "ID should be positive");

        // Step 4: Validate presence of a key
        Map<String, ?> responseMap = response.jsonPath().getMap("");
        assertTrue(responseMap.containsKey("page"), "Key 'page' is missing");

        // Step 5: Validate non-null field
        String firstEmail = response.jsonPath().getString("data[0].email");
        assertNotNull(firstEmail, "Email should not be null");

        // Step 6: Validate array size and content
        assertEquals(response.jsonPath().getList("data").size(), 6, "Data array size mismatch");
        assertTrue(response.jsonPath().getList("data.email").contains("byron.fields@reqres.in"));

        // Step 7: Pattern match
        assertTrue(email.matches("^[a-z]+\\.[a-z]+@reqres\\.in$"), "Email pattern mismatch");

        // Step 8: Validate using Hamcrest + Rest Assured chaining
        given()
            .basePath("/api/users")
            .queryParam("page", 2)
        .when()
            .get()
        .then()
            .statusCode(200)
            .body("data[3].email", equalTo("byron.fields@reqres.in"))
            .body("data.email", hasItem("george.edwards@reqres.in"))
            .body("data", hasSize(6))
            .body("data[0].id", greaterThan(0));

        // Step 9: Schema validation (Make sure schema file is in src/test/resources)
        given()
            .basePath("/api/users")
            .queryParam("page", 2)
        .when()
            .get()
        .then()
            .body(matchesJsonSchemaInClasspath("getReqResponseSchemaJson.json"));

        System.out.println("\n✅ All validations passed successfully.");
    }
    
    public static void responseValidation() {
    	        // Base URI
    	        RestAssured.baseURI = "https://reqres.in";
    	        // Step 1: Send GET Request
    	        Response response = given()
    	            .basePath("/api/users")
    	            .queryParam("page", 2)
    	        .when()
    	            .get();
    //	✅ ResponseValidationDemo.java
      // Print response
        System.out.println("Response:\n" + response.getBody().asPrettyString());
      //  Status Code
        assertEquals(response.getStatusCode(), 200, "Expected status code 200");
     // jsonPath
        String email = response.jsonPath().getString("data[3].email");
        int id = response.jsonPath().getInt("data[3].id");
        assertEquals(email, "byron.fields@reqres.in", "Email mismatch");
        assertTrue(id > 0, "ID should be positive");
     // presence of a key
        Map<String, ?> responseMap = response.jsonPath().getMap("");
        assertTrue(responseMap.containsKey("page"), "Key 'page' is missing");
     // non-null field
        String firstEmail = response.jsonPath().getString("data[0].email");
        assertNotNull(firstEmail, "Email should not be null");
     //  array size and content
        assertEquals(response.jsonPath().getList("data").size(), 6, "Data array size mismatch");
        assertTrue(response.jsonPath().getList("data.email").contains("byron.fields@reqres.in"));
     // Pattern match
        assertTrue(email.matches("^[a-z]+\\.[a-z]+@reqres\\.in$"), "Email pattern mismatch");
     // Step 8: Validate using Hamcrest + Rest Assured chaining
        given()   .basePath("/api/users")  .queryParam("page", 2) .when() .get()
        .then()
            .statusCode(200)
            .body("data[3].email", equalTo("byron.fields@reqres.in"))
            .body("data.email", hasItem("george.edwards@reqres.in"))
            .body("data", hasSize(6))
            .body("data[0].id", greaterThan(0))
            .body(matchesJsonSchemaInClasspath("getReqResponseSchemaJson.json"));
    	    }
    	
	}


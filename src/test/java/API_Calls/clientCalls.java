package API_Calls;

import POJOS.AddUserRequestPOJO;
import POJOS.AddUserResponsePOJO;
import POJOS.GetUserResponsePOJO;
import POJOS.Payloads;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class clientCalls {

    public AddUserResponsePOJO performPOST(AddUserRequestPOJO payload){
               return given()
                .contentType(ContentType.JSON)
                .headers("x-api-key","reqres-free-v1")
                .body(payload)
                        .log()
                        .all()
                        .when()
                        .post("https://reqres.in/api/users")
                        .then()
                        .log().all()
                        .extract()
                        .as(AddUserResponsePOJO.class);

    }

    public GetUserResponsePOJO performGET(Object id){
        return given()
                .contentType(ContentType.JSON)
                .headers("x-api-key","reqres-free-v1")
                .log().all()
                .when()
                .get("/users/"+id)
                .then()
                .log().all()
                .statusCode(200)
                .extract()
                .as(GetUserResponsePOJO.class);

    }


}

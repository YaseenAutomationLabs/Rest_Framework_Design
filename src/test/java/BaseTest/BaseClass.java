package BaseTest;

import POJOS.AddUserRequestPOJO;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseClass {

    AddUserRequestPOJO requestpayload= new AddUserRequestPOJO();

    @BeforeClass
    public void setUp(){
        RestAssured.baseURI="https://reqres.in/api";
    }

    public AddUserRequestPOJO setupPayload(String name, String job){

        requestpayload.setJob(job);
        requestpayload.setName(name);

        return requestpayload;
    }
}

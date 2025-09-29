package TestCass;


import API_Calls.clientCalls;
import BaseTest.BaseClass;
import POJOS.AddUserRequestPOJO;
import POJOS.AddUserResponsePOJO;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static com.fasterxml.jackson.databind.type.LogicalType.Map;

public class AddUser extends BaseClass {
    clientCalls postcall= new clientCalls();
    String path="C:\\Users\\syaseen\\Documents\\Restoject\\src\\test\\java\\TestData\\testData.json";
    ObjectMapper mapper= new ObjectMapper();




@Test
public void Add_a_user() throws IOException {
    Map<String, String> hm=mapper.readValue(new File(path), Map.class);
    String name=hm.get("name");
    String job=hm.get("job");
    AddUserRequestPOJO request=setupPayload(name, job);
    AddUserResponsePOJO res=postcall.performPOST(request);
    Assert.assertEquals(res.getName(),"John Doe");
    System.out.println(res.getCreatedAt());
    Assert.assertTrue(res.getCreatedAt().contains("2025"));

}

}

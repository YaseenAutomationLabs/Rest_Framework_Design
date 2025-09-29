package TestCass;

import API_Calls.clientCalls;
import BaseTest.BaseClass;
import POJOS.GetUserResponsePOJO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class getUsetTest extends BaseClass {

    @Test
    public  void getUserTest() throws IOException {
        String path= System.getProperty("user.dir")+"\\src\\test\\java\\TestData\\GetResponse.json";
        //C:\Users\syaseen\Documents\Restoject\src\test\java\TestData\GetResponse.json

        ObjectMapper mapper= new ObjectMapper();
       Map<String, Object> map=mapper.readValue(new File(path), Map.class);
       Object id= map.get("id");

        clientCalls api= new clientCalls();
        GetUserResponsePOJO res=api.performGET(id);
        Assert.assertEquals(res.getData().getFirst_name(),map.get("first_name"));
        Assert.assertEquals(res.getData().getEmail(),map.get("email"));
        Assert.assertEquals(res.getData().getId(),map.get("id"));
    }
}

package tests.api;

import framework.api.ApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UsersApiTest {

    @Test public void api01_getUsersStatus200() { Response r = ApiClient.baseRequest().when().get("/users"); Assert.assertEquals(r.statusCode(), 200); }
    @Test public void api02_getUsersContainsDataArray() { Response r = ApiClient.baseRequest().when().get("/users"); Assert.assertTrue(r.jsonPath().getList("id").size() > 0); }
    @Test public void api03_singleUserStatus200() { Response r = ApiClient.baseRequest().when().get("/users/1"); Assert.assertEquals(r.statusCode(), 200); }
    @Test public void api04_singleUserIdMatches() { Response r = ApiClient.baseRequest().when().get("/users/2"); Assert.assertEquals((int) r.jsonPath().getInt("id"), 2); }
    @Test public void api05_unknownUser404() { Response r = ApiClient.baseRequest().when().get("/users/99999"); Assert.assertEquals(r.statusCode(), 404); }
    @Test public void api06_createUser201() { Response r = ApiClient.baseRequest().body("{\"name\":\"morpheus\",\"email\":\"morpheus@example.com\"}").when().post("/users"); Assert.assertEquals(r.statusCode(), 201); }
    @Test public void api07_updateUser200() { Response r = ApiClient.baseRequest().body("{\"name\":\"updated\"}").when().put("/users/2"); Assert.assertEquals(r.statusCode(), 200); }
    @Test public void api08_patchUser200() { Response r = ApiClient.baseRequest().body("{\"username\":\"tester\"}").when().patch("/users/2"); Assert.assertEquals(r.statusCode(), 200); }
    @Test public void api09_deleteUser200or204() { Response r = ApiClient.baseRequest().when().delete("/users/2"); Assert.assertTrue(r.statusCode() == 200 || r.statusCode() == 204); }
    @Test public void api10_postsEndpoint200() { Response r = ApiClient.baseRequest().when().get("/posts"); Assert.assertEquals(r.statusCode(), 200); }
}

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.restassured.response.Response;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class resPut {
    public static String token = "y0__wgBEM7dzrwHGNuWAyD9vYSlF0uxk4iSXkjUxBxw1GhYOVWkarys";
    public static String URL = "https://cloud-api.yandex.net";
    @Test
    public void resput1(){
        Response test =
                given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                        .header("Authorization", token)
                        .queryParam("path", "disk:/Musiccc1234")
                .put(URL + "/v1/disk/resources")
                .then()
                .extract()
                .response();
        test.prettyPrint();
        assertEquals(201, test.getStatusCode());

    }
    @Test
    public void resput2(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .queryParam("path", "Music2")
                        .put(URL + "/v1/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(409, test.getStatusCode());

    }
    @Test
    public void resput3(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", 1)
                        .queryParam("path", "disk:/Music")
                        .put(URL + "/v1/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(401, test.getStatusCode());

    }
    @Test
    public void resput4(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", 1)
                        .queryParam("path", "disk:/Music")
                        .put(URL + "/v11/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(404, test.getStatusCode());

    }

}

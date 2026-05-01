import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import io.restassured.response.Response;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class resGet {
    public static String token = "y0__wgBEM7dzrwHGNuWAyD9vYSlF0uxk4iSXkjUxBxw1GhYOVWkarys";
    public static String URL = "https://cloud-api.yandex.net";
    @Test
    public void resget1(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .get(URL + "/v1/disk/resources/files")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(200, test.getStatusCode());

    }
    @Test
    public void resget2(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", 1)
                        .get(URL + "/v1/disk/resources/files")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(401, test.getStatusCode());

    }
    @Test
    public void resget3() {
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .get(URL + "/v11/disk/resources/files")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(404, test.getStatusCode());
    }
    @Test
    public void resget4() {
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .body("""
                                "limit": 0,
                                  "offset": 0
                                """)
                        .get(URL + "/v1/disk/resources/files")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(400, test.getStatusCode());
    }

}

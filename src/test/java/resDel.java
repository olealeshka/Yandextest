import io.restassured.response.Response;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class resDel {
    public static String token = "y0__wgBEM7dzrwHGNuWAyD9vYSlF0uxk4iSXkjUxBxw1GhYOVWkarys";
    public static String URL = "https://cloud-api.yandex.net";
    @Test
    public void resdel(){
        Response test =
                given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                        .header("Authorization", token)
                        .queryParam("from", "disk:/Music123")
                .delete(URL + "/v1/disk/resources")
                .then()
                .extract()
                .response();
        test.prettyPrint();
        assertEquals(200, test.getStatusCode());

    }
    @Test
    public void resdel2(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .queryParam("from", "disk:/123")
                        .delete(URL + "/v1/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(404, test.getStatusCode());

    }
    @Test
    public void resdel3() {
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", 1)
                        .queryParam("from", "disk:/123")
                        .delete(URL + "/v1/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(401, test.getStatusCode());
    }
    @Test
    public void respost4(){
        Response test =
                given()
                        .header("Content-Type", "application/json")
                        .header("Accept", "application/json")
                        .header("Authorization", token)
                        .queryParam("from", "disk:/Music1234")
                        .queryParam("force_async", "true")
                        .delete(URL + "/v1/disk/resources")
                        .then()
                        .extract()
                        .response();
        test.prettyPrint();
        assertEquals(202, test.getStatusCode());

    }


}

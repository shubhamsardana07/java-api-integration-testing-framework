package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void configureApi() {
        RestAssured.baseURI = System.getProperty("baseUrl", "https://jsonplaceholder.typicode.com");
    }
}

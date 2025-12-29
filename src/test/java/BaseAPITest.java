import data.TestData;
import io.restassured.RestAssured;
import org.junit.Before;

public class BaseAPITest {
    @Before
    public void setUp() {
        RestAssured.baseURI = TestData.BASE_URI;
    }
}

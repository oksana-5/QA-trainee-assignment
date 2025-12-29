import builders.AdBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;

import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.AdSteps.*;

public class GetAllUserAdsTest extends BaseAPITest {
    @Test
    public void getAllUserAdsSuccessfulTest() {
        AdBuilder adBuilder = new AdBuilder.Builder()
                .withSellerId(111111)
                .withName("111")
                .withPrice(111)
                .withStatistics(
                        new AdBuilder.Statistics.StatisticsBuilder()
                                .withLikes(11)
                                .withViewCount(11)
                                .withContacts(11)
                                .build()
                )
                .build();

        Response createResponse = createAd(adBuilder);

        createAd(adBuilder);

        int sellerId = createResponse.jsonPath().getInt("sellerId");
        String id = createResponse.jsonPath().getString("id");

        getAllUserAds(sellerId)
                .then()
                .statusCode(HTTP_OK)
                .contentType(ContentType.JSON)
                .body("id", equalTo(111111))
                .body("name", equalTo("111"))
                .body("price", equalTo(111))
                .body("createdAt", notNullValue())
                .body("statistics", notNullValue());

        deleteAd(id);

    }

    @Test
    public void getAllUserAdsByNonexistentSellerIdTest() {

        getAllUserAds(587346)
                .then()
                .contentType(ContentType.JSON)
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }
}

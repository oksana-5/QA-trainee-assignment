import builders.AdBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static java.net.HttpURLConnection.HTTP_OK;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.AdSteps.*;

public class CreateAdTest extends BaseAPITest {

    @Test
    public void createAdSuccessfulTest() {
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

        createAd(adBuilder)
                .then()
                .statusCode(HTTP_OK)
                .contentType(ContentType.JSON)
                .body("id", equalTo(111111))
                .body("name", equalTo("111"))
                .body("price", equalTo(111))
                .body("statistics", notNullValue());

        String id = createResponse.jsonPath().getString("id");

        deleteAd(id);

    }

    @Test
    public void createAdWithoutBodyTest() {
        createAdWithoutBody()
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .contentType(ContentType.JSON)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInSellerIdTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": \"111\",%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 100,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 30%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithIntegerInNameTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": 111,%n" +
                        "  \"price\": 100,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 30%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInPriceTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": \"test\",%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 30%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInStatisticsTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": \"test\"%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInLikesTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": \"10\",%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 30%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInViewCountTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": \"10\",%n" +
                        "    \"contacts\": 30%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithStringInContactsTest() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": \"10\"%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }

    @Test
    public void createAdWithNumberGreaterThanIntInSellerId() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 123456789012,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 10%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }

    @Test
    public void createAdWithNumberGreaterThanIntInPrice() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 123456789012,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 10%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }

    @Test
    public void createAdWithNumberGreaterThanIntInLikes() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 123456789012,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 10%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }

    @Test
    public void createAdWithNumberGreaterThanIntInViewCount() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 123456789012,%n" +
                        "    \"contacts\": 10%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }

    @Test
    public void createAdWithNumberGreaterThanIntInContacts() {
        String invalidJson = String.format(
                "{%n" +
                        "  \"sellerID\": 111111,%n" +
                        "  \"name\": \"test\",%n" +
                        "  \"price\": 111,%n" +
                        "  \"statistics\": {%n" +
                        "    \"likes\": 10,%n" +
                        "    \"viewCount\": 20,%n" +
                        "    \"contacts\": 123456789012%n" +
                        "  }%n" +
                        "}"
        );

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(invalidJson)
                .when()
                .post("/api/1/item")
                .then()
                .log().all()
                .statusCode(HTTP_BAD_REQUEST)
                .body("result", notNullValue())
                .body("status", notNullValue());

    }
}
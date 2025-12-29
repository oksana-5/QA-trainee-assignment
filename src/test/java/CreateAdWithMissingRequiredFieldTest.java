import builders.AdBuilder;
import io.restassured.http.ContentType;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static java.net.HttpURLConnection.HTTP_BAD_REQUEST;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.AdSteps.createAd;

@RunWith(Parameterized.class)
public class CreateAdWithMissingRequiredFieldTest extends BaseAPITest {

    private final String testName;
    private final Integer sellerId;
    private final String name;
    private final Integer price;
    private final AdBuilder.Statistics statistics;

    public CreateAdWithMissingRequiredFieldTest(String testName, Integer sellerId, String name, Integer price, AdBuilder.Statistics statistics) {
        this.testName = testName;
        this.sellerId = sellerId;
        this.name = name;
        this.price = price;
        this.statistics = statistics;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> data() {

        AdBuilder.Statistics statistics = new AdBuilder.Statistics.StatisticsBuilder()
                .withLikes(11)
                .withViewCount(111)
                .withContacts(11)
                .build();

        return Arrays.asList(new Object[][]{

                {"Create ad without sellerId", null, "111", 111, statistics},
                {"Create ad without name", 111111, null, 111, statistics},
                {"Create ad without price", 111111, "111", null, statistics},
                {"Create ad without statistics", 111111, "111", 111, null},
                {"Create ad with statistics without likes", 111111, "111", 111,
                        new AdBuilder.Statistics.StatisticsBuilder()
                                .withViewCount(111)
                                .withContacts(11)
                                .build()
                },
                {"Create ad with statistics without viewCount", 111111, "111", 111,
                        new AdBuilder.Statistics.StatisticsBuilder()
                                .withLikes(11)
                                .withContacts(11)
                                .build()
                },
                {"Create ad with statistics without contacts", 111111, "111", 111,
                        new AdBuilder.Statistics.StatisticsBuilder()
                                .withLikes(11)
                                .withViewCount(111)
                                .build()
                },
                {"Create ad with empty name", 111111, "", 111, statistics},
                {"Create ad with empty statistics", 111111, "111", 111,
                        new AdBuilder.Statistics.StatisticsBuilder()
                                .build()
                }
        });
    }

    @Test
    public void createAdWithMissingRequiredFieldTest() {
        AdBuilder.Builder builder = new AdBuilder.Builder();

        if (sellerId != null) {
            builder.withSellerId(sellerId);
        }
        if (name != null) {
            builder.withName(name);
        }
        if (price != null) {
            builder.withPrice(price);
        }
        if (statistics != null) {
            builder.withStatistics(statistics);
        }

        AdBuilder adBuilder = builder.build();

        createAd(adBuilder)
                .then()
                .statusCode(HTTP_BAD_REQUEST)
                .contentType(ContentType.JSON)
                .body("result", notNullValue())
                .body("status", notNullValue());
    }
}

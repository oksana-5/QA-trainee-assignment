package steps;

import builders.AdBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static data.Endpoints.*;
import static io.restassured.RestAssured.given;

public class AdSteps {

    public static Response createAd(AdBuilder adBuilder) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(adBuilder)
                .when()
                .post(PATH_CREATE_AD)
                .then()
                .log().all()
                .extract().response();
    }

    public static Response createAdWithoutBody() {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .post(PATH_CREATE_AD)
                .then()
                .log().all()
                .extract().response();
    }


    public static Response getAdById(String id) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .when()
                .get(PATH_GET_AD_BY_ID);
    }

    public static Response getAdStatistics(String id) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .when()
                .get(PATH_GET_AD_STATISTICS);
    }


    public static Response getAllUserAds(int sellerId) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("sellerID", sellerId)
                .when()
                .get(PATH_GET_ALL_USER_ADS);
    }

    public static void deleteAd(String id) {
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", id)
                .when()
                .delete(PATH_DELETE_AD_BY_ID);
    }
}

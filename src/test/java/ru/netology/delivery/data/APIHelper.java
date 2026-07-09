package ru.netology.delivery.data;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;


public class APIHelper {

    private static final RequestSpecification requestSpec = new RequestSpecBuilder()
            .setBaseUri("http://localhost")
            .setPort(9999)
            .setAccept(ContentType.JSON)
            .setContentType(ContentType.JSON)
            .log(io.restassured.filter.log.LogDetail.ALL)
            .build();


    private APIHelper() {

    }


    static void sendRequest(DataGenerator.Registration.RegistrationDto user) {
        given()
                .spec(requestSpec)
                .body(user)
                .when()
                .log().all()
                .post("/api/system/users")
                .then()
                .log().all()
                .statusCode(200);   // или HttpStatus.SC_OK
    }
}
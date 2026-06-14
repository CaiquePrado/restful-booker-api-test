package client;

import static io.restassured.RestAssured.given;
import static utils.Constants.*;

import dto.request.CreateBookingDTO;
import dto.request.CreateTokenDTO;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class BookerClient {

  protected RequestSpecification requestSpec;

  public ValidatableResponse createToken (CreateTokenDTO body) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .body(body)
            .when()
            .post("/auth")
            .then();
  }

  public ValidatableResponse getBookingsIds () {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .when()
            .get(BOOKING_PATH)
            .then();
  }

  public ValidatableResponse getBooking (String id) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .when()
            .get(BOOKING_PATH + "/" + id)
            .then();
  }

  public ValidatableResponse createBooking (CreateBookingDTO body) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .body(body)
            .when()
            .post(BOOKING_PATH)
            .then();
  }

  public ValidatableResponse updateBooking (String id, CreateBookingDTO body) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .body(body)
            .when()
            .put(BOOKING_PATH + "/" + id)
            .then();
  }

  public ValidatableResponse partialUpdateBooking (String id, CreateBookingDTO body) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .body(body)
            .when()
            .patch(BOOKING_PATH + "/" + id)
            .then();
  }

  public ValidatableResponse deleteBooking (String id) {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .when()
            .delete(BOOKING_PATH + "/" + id)
            .then();
  }

  public ValidatableResponse healthcheck () {
    return given()
            .spec(requestSpec)
            .header(ACCEPT, APPLICATION_JSON)
            .when()
            .get("/ping")
            .then();
  }
}

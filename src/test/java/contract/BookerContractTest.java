package contract;

import base.BaseTest;
import client.BookerClient;
import dto.request.CreateBookingDTO;
import factory.BookerFactory;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import static org.apache.http.HttpStatus.SC_OK;

public class BookerContractTest extends BaseTest {

    @Test(description = "Deve validar o contrato de resposta ao criar uma nova reserva")
    public void shouldValidateCreateBookingContract() {

        BookerClient bookerClient = new BookerClient(spec.request());
        CreateBookingDTO payload = BookerFactory.createValidBooking();

        bookerClient
                .createBooking(payload)
                .statusCode(SC_OK)
                .body(matchesJsonSchema(new File("src/test/resources/schemas/POST-booking-200.json")));
    }
}


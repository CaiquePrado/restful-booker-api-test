package smoke;

import base.BaseTest;
import client.BookerClient;
import dto.request.CreateBookingDTO;
import dto.response.BookingResponseDTO;
import factory.BookerFactory;
import org.testng.annotations.Test;

import static factory.BookerFactory.validLoginUser;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class BookerSmokeTest extends BaseTest {

    private BookerClient bookerClient;

    @Test(description = "Deve criar um token de autenticação com sucesso")
    public void shouldCreateTokenSuccessfully() {

         bookerClient = new BookerClient(spec.request());

        bookerClient
                .createToken(validLoginUser())
                .statusCode(SC_OK)
                .body("token", notNullValue());
    }

    @Test(description = "Deve criar uma nova reserva com sucesso")
    public void shouldCreateBookingSuccessfully() {
        bookerClient = new BookerClient(spec.request());
        CreateBookingDTO payload = BookerFactory.createValidBooking();

        BookingResponseDTO response = bookerClient
                .createBooking(payload)
                .statusCode(SC_OK)
                .extract()
                .as(BookingResponseDTO.class);

        assertNotNull(response.getBookingid(), "O ID da reserva gerada não deveria ser nulo");
        assertEquals(response.getBooking().getFirstname(), payload.getFirstname());
        assertEquals(response.getBooking().getLastname(), payload.getLastname());
        assertEquals(response.getBooking().getTotalprice(), payload.getTotalprice());
        assertEquals(response.getBooking().getDepositpaid(), payload.getDepositpaid());
        assertEquals(response.getBooking().getBookingdates().getCheckin(), payload.getBookingdates().getCheckin());
        assertEquals(response.getBooking().getBookingdates().getCheckout(), payload.getBookingdates().getCheckout());
        assertEquals(response.getBooking().getAdditionalneeds(), payload.getAdditionalneeds());
    }
}

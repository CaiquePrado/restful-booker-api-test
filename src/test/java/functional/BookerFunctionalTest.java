package functional;

import base.BaseTest;
import client.BookerClient;
import dto.request.CreateBookingDTO;
import factory.BookerFactory;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.greaterThan;
import static org.testng.Assert.assertEquals;

import static org.apache.http.HttpStatus.SC_CREATED;

public class BookerFunctionalTest extends BaseTest {

    private BookerClient bookerClient;

    private String criarReservaEObterId(CreateBookingDTO payload) {
        bookerClient = new BookerClient(spec.request());

        Integer bookingId = bookerClient
                .createBooking(payload)
                .statusCode(SC_OK)
                .extract()
                .path("bookingid");

        return String.valueOf(bookingId);
    }

    private void autenticarClient() {
        String token = bookerClient
                .createToken(BookerFactory.validLoginUser())
                .statusCode(SC_OK)
                .extract().path("token");

        bookerClient = new BookerClient(spec.request().cookie("token", token));
    }

    @Test(description = "Deve listar os IDs das reservas com sucesso")
    public void shouldGetAllBookingsIds() {
        bookerClient = new BookerClient(spec.request());
        bookerClient
                .getBookingsIds()
                .statusCode(SC_OK)
                .body("size()", greaterThan(0));
    }

    @Test(description = "Deve buscar uma reserva específica por ID com sucesso")
    public void shouldGetBookingById() {
        CreateBookingDTO expectedBooking = BookerFactory.createValidBooking();
        String idGerado = criarReservaEObterId(expectedBooking);

        CreateBookingDTO actualBooking = bookerClient
                .getBooking(idGerado)
                .statusCode(SC_OK)
                .extract()
                .as(CreateBookingDTO.class);

        assertEquals(actualBooking.getFirstname(), expectedBooking.getFirstname());
        assertEquals(actualBooking.getLastname(), expectedBooking.getLastname());
        assertEquals(actualBooking.getTotalprice(), expectedBooking.getTotalprice());
        assertEquals(actualBooking.getDepositpaid(), expectedBooking.getDepositpaid());
        assertEquals(actualBooking.getBookingdates().getCheckin(), expectedBooking.getBookingdates().getCheckin());
        assertEquals(actualBooking.getBookingdates().getCheckout(), expectedBooking.getBookingdates().getCheckout());
        assertEquals(actualBooking.getAdditionalneeds(), expectedBooking.getAdditionalneeds());
    }

    @Test(description = "Deve atualizar uma reserva por completo com sucesso")
    public void shouldUpdateBookingSuccessfully() {
        String idGerado = criarReservaEObterId(BookerFactory.createValidBooking());
        autenticarClient();

        CreateBookingDTO updatePayload = BookerFactory.updateValidBooking();

        CreateBookingDTO updatedBooking = bookerClient
                .updateBooking(idGerado, updatePayload)
                .statusCode(SC_OK)
                .extract()
                .as(CreateBookingDTO.class);

        assertEquals(updatedBooking.getFirstname(), updatePayload.getFirstname());
        assertEquals(updatedBooking.getLastname(), updatePayload.getLastname());
        assertEquals(updatedBooking.getTotalprice(), updatePayload.getTotalprice());
        assertEquals(updatedBooking.getAdditionalneeds(), updatePayload.getAdditionalneeds());
    }

    @Test(description = "Deve atualizar parcialmente uma reserva com sucesso")
    public void shouldPartiallyUpdateBookingSuccessfully() {
        CreateBookingDTO originalBooking = BookerFactory.createValidBooking();
        String idGerado = criarReservaEObterId(originalBooking);
        autenticarClient();

        CreateBookingDTO partialPayload = BookerFactory.partialUpdateBooking();

        CreateBookingDTO updatedBooking = bookerClient
                .partialUpdateBooking(idGerado, partialPayload)
                .statusCode(SC_OK)
                .extract()
                .as(CreateBookingDTO.class);

        assertEquals(updatedBooking.getFirstname(), partialPayload.getFirstname());
        assertEquals(updatedBooking.getLastname(), partialPayload.getLastname());
        assertEquals(updatedBooking.getTotalprice(), originalBooking.getTotalprice());
        assertEquals(updatedBooking.getDepositpaid(), originalBooking.getDepositpaid());
    }

    @Test(description = "Deve deletar uma reserva com sucesso")
    public void shouldDeleteBookingSuccessfully() {
        String idGerado = criarReservaEObterId(BookerFactory.createValidBooking());
        autenticarClient();

        bookerClient
                .deleteBooking(idGerado)
                .statusCode(SC_CREATED);
    }
}
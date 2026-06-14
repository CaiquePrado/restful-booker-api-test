package factory;

import dto.request.BookingDatesDTO;
import dto.request.CreateBookingDTO;
import dto.request.CreateTokenDTO;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.datafaker.Faker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class BookerFactory {

    private static final Faker faker = new Faker(Locale.US);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static CreateTokenDTO validLoginUser() {
        return CreateTokenDTO.builder()
                .username("admin")
                .password("password123")
                .build();
    }

    public static CreateBookingDTO createValidBooking() {
        String checkin = LocalDate.now().format(formatter);
        String checkout = LocalDate.now().plusDays(5).format(formatter);

        return CreateBookingDTO.builder()
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .totalprice(faker.number().numberBetween(50, 999))
                .depositpaid(faker.bool().bool())
                .bookingdates(BookingDatesDTO.builder()
                        .checkin(checkin)
                        .checkout(checkout)
                        .build())
                .additionalneeds(faker.food().dish())
                .build();
    }

    public static CreateBookingDTO updateValidBooking() {
        String checkin = LocalDate.now().plusMonths(1).format(formatter);
        String checkout = LocalDate.now().plusMonths(1).plusDays(7).format(formatter);

        return CreateBookingDTO.builder()
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .totalprice(faker.number().numberBetween(1000, 5000))
                .depositpaid(true)
                .bookingdates(BookingDatesDTO.builder()
                        .checkin(checkin)
                        .checkout(checkout)
                        .build())
                .additionalneeds(faker.beer().name() + " and Dinner")
                .build();
    }

    public static CreateBookingDTO partialUpdateBooking() {
        return CreateBookingDTO.builder()
                .firstname(faker.name().firstName())
                .lastname(faker.name().lastName())
                .build();
    }
}

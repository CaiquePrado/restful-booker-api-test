package healthcheck;

import base.BaseTest;

import client.BookerClient;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.CoreMatchers.is;

public class BookerHealthCheckTest extends BaseTest {

    @Test(description = "Deve validar que a API está disponível")
    public void shouldValidateHealthCheck() {

        BookerClient bookerClient = new BookerClient(spec.request());

        bookerClient
                .healthcheck()
                .statusCode(SC_CREATED)
                .body(is("Created"));
    }
}
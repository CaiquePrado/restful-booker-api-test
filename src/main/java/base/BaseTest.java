package base;

import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import static io.restassured.http.ContentType.JSON;

import io.restassured.builder.RequestSpecBuilder;
import config.PropertiesUtils;


@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class BaseTest {
  private static final String BOOKER_URI = "booker-baseuri";

  protected static final RequestSpecification spec = new RequestSpecBuilder()
          .setContentType(JSON)
          .setAccept(JSON)
          .setBaseUri(PropertiesUtils.getBaseURI(BOOKER_URI))
          .addFilter(new ResponseLoggingFilter())
          .addFilter(new RequestLoggingFilter())
          .build();
}

package builders;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecBuilderUtil {

    public static ResponseSpecification getResponseSpec(int statusCode) {

        return new ResponseSpecBuilder()
                .expectStatusCode(statusCode)
                .build();
    }
}
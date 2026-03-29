package builders;

import config.EnvironmentManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;


public class RequestSpecBuilderUtil {

    // 🔹 ADD PLACE (POST) Request Spec
    public static RequestSpecification AddPlaceSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(EnvironmentManager.getBaseUrl())
                .addQueryParam("key", EnvironmentManager.getApiKey())
                .addHeader("Content-Type", "application/json")
                .build();


    }
}
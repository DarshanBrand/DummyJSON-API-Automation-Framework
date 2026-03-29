package payloads;

import Pojo.AddPlaceRequest;
import Pojo.Location;

import utils.RandomUtils;

import java.util.Arrays;

public class AddPlacePayloadBuilder {

    public static AddPlaceRequest buildAddPlacePayload() {

        Location loc = new Location();
        loc.setLat(-38.383494);
        loc.setLng(33.427362);

        AddPlaceRequest request = new AddPlaceRequest();
        request.setLocation(loc);
        request.setAccuracy(50);
        request.setName(RandomUtils.getRandomName()); // 🔥 dynamic
        request.setPhone_number("(+91) 983 893 3937");
        request.setAddress("29, side layout, cohen 09");
        request.setTypes(Arrays.asList("shoe park", "shop"));
        request.setWebsite("http://google.com");
        request.setLanguage("French-IN");

        return request;
    }
}
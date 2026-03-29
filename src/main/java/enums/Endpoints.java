package enums;

public enum Endpoints {

    // 📍 GOOGLE MAPS APIs

    ADD_PLACE("/maps/api/place/add/json"),
    GET_PLACE("/maps/api/place/get/json"),
    UPDATE_PLACE("/maps/api/place/update/json"),
    DELETE_PLACE("/maps/api/place/delete/json");

    private String path;

    Endpoints(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
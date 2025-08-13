package lk.ijse.pahasarastudiofp.entity;

public class EventLocation {
    private int eventId;
    private String address;
    private String locationType;
    private String venueType;

    public EventLocation() {
    }

    public EventLocation(int eventId, String address, String locationType, String venueType) {
        this.eventId = eventId;
        this.address = address;
        this.locationType = locationType;
        this.venueType = venueType;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLocationType() {
        return locationType;
    }

    public void setLocationType(String locationType) {
        this.locationType = locationType;
    }

    public String getVenueType() {
        return venueType;
    }

    public void setVenueType(String venueType) {
        this.venueType = venueType;
    }

    @Override
    public String toString() {
        return "EventLocation{" +
                "eventId=" + eventId +
                ", address='" + address + '\'' +
                ", locationType='" + locationType + '\'' +
                ", venueType='" + venueType + '\'' +
                '}';
    }
}
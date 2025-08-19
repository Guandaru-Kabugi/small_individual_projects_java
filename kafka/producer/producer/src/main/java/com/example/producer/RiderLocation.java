package com.example.producer;

public class RiderLocation {

    private Long id;
    private String location;
    private String riderName;

    public RiderLocation() {
    }

    public RiderLocation(Long id, String riderName, String location) {
        this.id = id;
        this.riderName = riderName;
        this.location = location;
    }

    public String getRiderName() {
        return riderName;
    }

    public void setRiderName(String riderName) {
        this.riderName = riderName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}

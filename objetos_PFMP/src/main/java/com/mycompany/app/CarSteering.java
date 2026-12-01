package com.mycompany.app;

public class CarSteering {
    private String steeringType;
    private boolean powerSteering;

    public CarSteering(String steeringType, boolean powerSteering) {
        this.steeringType = steeringType;
        this.powerSteering = powerSteering;
    }

    public String getSteeringType() {
        return steeringType;
    }

    public void setSteeringType(String steeringType) {
        this.steeringType = steeringType;
    }

    public boolean hasPowerSteering() {
        return powerSteering;
    }

    public void setPowerSteering(boolean powerSteering) {
        this.powerSteering = powerSteering;
    }
}

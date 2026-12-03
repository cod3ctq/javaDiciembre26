package com.mycompany.app;

public class CarTransmission {
    private String transmissionType;
    private int numberOfGears;

    public CarTransmission(String transmissionType, int numberOfGears) {
        this.transmissionType = transmissionType;
        this.numberOfGears = numberOfGears;
    }

    public String getTransmissionType() {
        return transmissionType;
    }

    public void setTransmissionType(String transmissionType) {
        this.transmissionType = transmissionType;
    }

    public int getNumberOfGears() {
        return numberOfGears;
    }

    public void setNumberOfGears(int numberOfGears) {
        this.numberOfGears = numberOfGears;
    }
}

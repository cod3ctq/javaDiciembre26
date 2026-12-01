package com.mycompany.app;

public class CarBrakes {
    private String brakeType;
    private boolean abs;

    public CarBrakes(String brakeType, boolean abs) {
        this.brakeType = brakeType;
        this.abs = abs;
    }

    public String getBrakeType() {
        return brakeType;
    }

    public void setBrakeType(String brakeType) {
        this.brakeType = brakeType;
    }

    public boolean hasAbs() {
        return abs;
    }

    public void setAbs(boolean abs) {
        this.abs = abs;
    }
}

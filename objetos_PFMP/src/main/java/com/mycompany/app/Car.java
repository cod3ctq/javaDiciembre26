package com.mycompany.app;

public class Car {

    // Propiedades del automóvil
    private String make;
    private String model;
    private int year;

    // Componentes del automóvil
    private final CarTransmission transmission;
    private final CarBrakes brakes;
    private final CarSteering steering;
    private final CarEngine engine;

    // Constructor
    public Car(
        String make,
        String model,
        int year,
        String engineType,
        int horsepower,
        String transmissionType,
        int numberOfGears,
        String brakeType,
        boolean abs,
        String steeringType,
        boolean powerSteering
    ) {
        this.make = make;
        this.model = model;
        this.year = year;

        this.engine = new CarEngine(
            engineType,
            horsepower
        );

        this.transmission = new CarTransmission(
            transmissionType,
            numberOfGears
        );

        this.brakes = new CarBrakes(
            brakeType,
            abs
        );

        this.steering = new CarSteering(
            steeringType,
            powerSteering
        );
    }

    // Getters
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public CarEngine getEngine() {
        return engine;
    }

    public CarTransmission getTransmission() {
        return transmission;
    }

    public CarBrakes getBrakes() {
        return brakes;
    }

    public CarSteering getSteering() {
        return steering;
    }

    @Override
    public String toString() {
        return "Make: " + make
            + "\nModel: " + model
            + "\nYear: " + year
            + "\nEngine type: " + engine.getEngineType()
            + "\nHorsepower: " + engine.getHorsepower()
            + "\nTransmission: " + transmission.getTransmissionType()
            + "\nNumber of gears: " + transmission.getNumberOfGears()
            + "\nBrake type: " + brakes.getBrakeType()
            + "\nABS: " + brakes.hasAbs()
            + "\nSteering type: " + steering.getSteeringType()
            + "\nPower steering: " + steering.hasPowerSteering();
    }
}
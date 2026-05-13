package com.rapido.util;

public class EtaCalculator {

    // Average driver speed in km/h
    private static final double
            AVERAGE_SPEED = 40.0;

    // Calculate ETA
    public static double calculateETA(
            double distance) {

        return distance /
                AVERAGE_SPEED;
    }
}
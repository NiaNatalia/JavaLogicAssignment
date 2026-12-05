package org.example.fundamental;

public class EVChargingStationTest {

    public static void main(String[] args){

        EVChargingStation station =
                new EVChargingStation("ST-001", 100);

        boolean result = station.startCharging(80);

        double previousPower = station.stopCharging();

        System.out.println("Carging started: " + result);
        System.out.println("Previous power: " + previousPower);
        System.out.println("Current power: " + station.getCurrentPowerKw());
    }
}

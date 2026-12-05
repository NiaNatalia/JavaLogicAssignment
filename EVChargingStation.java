package org.example.fundamental;

public class EVChargingStation {

    private String stationId;
    private double maxCapacityKw;
    private double currentPowerKw;
    private boolean isActive;

    public EVChargingStation(String stationId, double maxCapacityKw){

        if (stationId == null || stationId.trim().isEmpty()){
            this.stationId = "STATION-001";
        } else {
            this.stationId = stationId;
        }

        if (maxCapacityKw <= 0) {
            this.maxCapacityKw = 50.0;
        } else {
            this.maxCapacityKw = maxCapacityKw;
        }

        this.currentPowerKw = 0;
        this.isActive = true;
    }

    public String getStationId(){
        return stationId;

        }

    public double getMaxCapacityKw() {
        return maxCapacityKw;
    }

    public double getCurrentPowerKw(){
        return currentPowerKw;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active){

        this.isActive = active;
        if (active == false){
            this.currentPowerKw =0;
        }
    }

    public boolean startCharging(double requestedKw){

    if (isActive == true && requestedKw > 0 && requestedKw <= maxCapacityKw){

        this.currentPowerKw = requestedKw;
        return true;

    }

        return false;
    }

    public double stopCharging() {

    double previousPower = currentPowerKw;

    this.currentPowerKw =0;

    return previousPower;
    }
}

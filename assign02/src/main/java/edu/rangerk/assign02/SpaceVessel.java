package edu.rangerk.assign02;

public class SpaceVessel {
    private String vesselName = "";
    private int length = 0;
    private int weight = 0;

    public String getName() {
        return vesselName;
    }
    public int getLength() {
        return length;
    }
    public int getWeight() {
        return weight;
    }

    public void setName(String name) {
        vesselName = name;
    }
    public void setLength(int feet) {
        length = feet;
    }
    public void setWeight(int pounds) {
        weight = pounds;
    }

    public String getLengthString() {
        double meters = length * 0.3048;
        String returnVal = length + " ft. (" + String.format("%.2f", meters) + " m)";
        return returnVal;
    }

    public String getWeightString() {
        double kilos = weight * 0.4536;
        String returnVal = weight + " lbs. (" + String.format("%.2f", kilos) + " kg)";
        return returnVal;
    }

    public String toString() {
        String returnVal = "NAME: " + vesselName + "\nLENGTH: " + getLengthString() + "\nWEIGHT: " + getWeightString() + "\n";
        return returnVal;
    }
}



package edu.rangerk.introbj.oregon;

public class Supplies {
    private int totalfood = 0;
    private int totalbullets = 0;
    private int totalaxels = 0;

    public int getTotalfood() {
        return totalfood;
    }

    public int getTotalbullets() {
        return totalbullets;
    }

    public int getTotalaxels() {
        return totalaxels;
    }

    public void setTotalfood(int food) {
        totalfood = food;
    }

    public void setTotalbullets(int bullets) {
        totalbullets = bullets;
    }

    public void setTotalaxels(int axles) {
        totalaxels = axles;
    }

    public boolean addTotalFood(int moreFood) {
        boolean success = false;
        int possibleFood = totalfood + moreFood;
        if(possibleFood >= 0) {
            totalfood = possibleFood;
            success = true;
        }
        return success;
    }

    public boolean addAxles(int moreAxles) {
        boolean success = false;
        int possibleAxe = totalfood + moreAxles;
        if(possibleAxe >= 0) {
            totalfood = possibleAxe;
            success = true;
        }
        return success;
    }

    public boolean addBullets(int moreBullets) {
        boolean success = false;
        int possibleBullets = totalfood + moreBullets;
        if(possibleBullets >= 0) {
            totalfood = possibleBullets;
            success = true;
        }
        return success;
    }

    public void set(SupplyType stype, int value) {
         switch(stype) {
            case FOOD -> setTotalfood(value);
            case BULLETS -> setTotalbullets(value);
            case AXLES -> setTotalaxels(value);
        }
    }

    public int get(SupplyType stype){
        return switch(stype){
            case FOOD -> getTotalfood();
            case BULLETS -> getTotalbullets();
            case AXLES -> getTotalaxels();
        };
    }

    public boolean add(SupplyType stype, int moreValue) {
        boolean success = false;
        int possibleTotal = get(stype) + moreValue;
        if(possibleTotal >= 0) {
            set(stype, possibleTotal);
            success = true;
        }
        return success;
    }

    public String toString(){
        StringBuilder sb =  new StringBuilder();
        sb.append("** SUPPLIES ***********\n");

        sb.append("* FOOD: ");
        sb.append(totalfood);
        sb.append("\n");

        sb.append("* AXLES: ");
        sb.append(totalaxels);
        sb.append("\n");

        sb.append("* BULLETS: ");
        sb.append(totalbullets);
        sb.append("\n");

        sb.append("***********************");

        return sb.toString();
    }


}

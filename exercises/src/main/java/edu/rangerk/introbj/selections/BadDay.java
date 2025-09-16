package edu.rangerk.introbj.selections;

import edu.rangerk.introbj.oregon.Disaster;

public class BadDay {

    public static void checkDisaster(Disaster d)
    {

        int totalFood = 100;

        switch (d)
        {
            case CHOLERA, DYSENTERY -> System.out.println("COUGH");
            case LOST_FOOD ->
            {
                totalFood -= 10;
                System.out.println("total food down to " + totalFood);
            }
            case WAGON_AXLE_BROKEN, WAGON_WHEEL_BROKEN ->
                    System.out.println("WAGON STOPPED. ");
            default -> System.out.println("ALL GOOD. ");
        }
    }
    public static void main(String [] args)
    {
        checkDisaster(Disaster.DYSENTERY);
        checkDisaster(Disaster.LOST_FOOD);
    }
}
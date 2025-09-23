package edu.rangerk.introbj.basic;

import java.util.Scanner;

public class FoodRantioner {

    public static void main(String [] args){
        double totalFood = 200;
        int numPeople = 5;
        final double RATIONS = 2.5;

        int x = (int)1.0;

        double foodPerDay = numPeople * RATIONS;

        double daysLeft = totalFood / foodPerDay;

    }
}

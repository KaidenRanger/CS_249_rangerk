package edu.rangerk.introbj.loops;

import java.util.Scanner;
import edu.rangerk.introbj.oregon.*;

public class DoWhileStore {
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);
        Supplies supplies = new Supplies();
        GeneralStore store = new GeneralStore();
        store.enter(input, supplies);
        System.out.println("DONE");
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package engineeringpointmain;

import java.util.Scanner;

/**
 *
 * @author BUHISAN_CPE113
 */
public class EngineeringpointMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println(" Distance and Slope Analyzer ");

        // Create at least three EngineeringPoint objects
        EngineeringPoint pointA = new EngineeringPoint(3, 4);
        EngineeringPoint pointB = new EngineeringPoint(9, 12);
        EngineeringPoint pointC = new EngineeringPoint(10, 20); // Shares X-coordinate with Point B

// My own point is point "Ç". So now it has a new point to caonnect to..
        //(Point A to Point B)
        analyzePair("Point A", pointA, "Point B", pointB);

        //(Point B to Point C)
        analyzePair("Point B", pointB, "Point C", pointC);

        // Point C coordinate updater
        pointC.setX(15);
        pointC.setY(4);

        //(Point A to updated Point C)
        analyzePair("Point A", pointA, "Point C (Updated)", pointC);
    }

    //Helper method to display formatted results and clean undefined slopes.
    private static void analyzePair(String Line1, EngineeringPoint p1, String Line2, EngineeringPoint p2) {
        System.out.println(Line1 + ": " + p1);
        System.out.println(Line2 + ": " + p2);
        System.out.println();

        double distance = p1.calculateDistance(p2);
        System.out.printf("Distance: %.2f units%n", distance);

        try {
            double slope = p1.calculateSlope(p2);
            System.out.printf("Slope: %.2f%n", slope);
        } catch (ArithmeticException e) {
            System.out.println("Slope: " + e.getMessage());
        }

        System.out.println(" ");
        System.out.println("******************************************");
        System.out.println(" ");
    }
}

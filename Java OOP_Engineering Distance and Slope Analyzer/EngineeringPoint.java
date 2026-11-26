/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package engineeringpointmain;

/**
 *
 * @author BUHISAN_CPE113
 */
public class EngineeringPoint {
    //Private attributes for encapsulation

    private double x;
    private double y;

    //The first line of code to be able to use X and Y. And be able to input values. And serves as an reference for the following codes. (The foundation)
    public EngineeringPoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Set X and Y
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    // To get X and Y
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    //Calculate Euclidean distance between this point and another
    public double calculateDistance(EngineeringPoint point) {
        double deltaX = point.getX() - this.x;
        double deltaY = point.getY() - this.y;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }

    //Calculate slope between this point and another
    public double calculateSlope(EngineeringPoint point) {
        double deltaX = point.getX() - this.x;
        double deltaY = point.getY() - this.y;

        //For vertical line where X coordinates are identical
        if (deltaX == 0) {
            throw new ArithmeticException("Undefined");
        }

        return deltaY / deltaX;
    }

    // Helper method for clean coordinate formatting
    @Override// As the name suggest, override the parent class.
    public String toString() {
        return String.format("(%.2f, %.2f)", x, y);
    }
}

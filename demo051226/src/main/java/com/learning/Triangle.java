package com.learning;

public class Triangle implements IShape, ITriangle{
    private double firstside;
    private double secondside;
    private double thirdside;
    private double height;
    
    public Triangle(double firstside, double secondside, double thirdside, double height) {
        this.firstside = firstside;
        this.secondside = secondside;
        this.thirdside = thirdside;
        this.height = height;
    }
    
    public Triangle(double firstside, double secondside, double thirdside) {
        this.firstside = firstside;
        this.secondside = secondside;
        this.thirdside = thirdside;
    }
    
    @Override
    public double area() {
        if(height == 0.0){
            double p = perimeter()/2;
            return Math.sqrt(p*(p-firstside)*(p-secondside)*(p-thirdside));
        }
        return firstside * height * 0.5;
    }
    @Override
    public double perimeter() {
        return firstside + secondside + thirdside;
    }

    public double getFirstside() {
        return firstside;
    }

    public void setFirstside(double firstside) {
        this.firstside = firstside;
    }

    public double getSecondside() {
        return secondside;
    }

    public void setSecondside(double secondside) {
        this.secondside = secondside;
    }

    public double getThirdside() {
        return thirdside;
    }

    public void setThirdside(double thirdside) {
        this.thirdside = thirdside;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    
}

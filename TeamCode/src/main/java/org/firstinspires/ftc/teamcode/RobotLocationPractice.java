package org.firstinspires.ftc.teamcode;

public class RobotLocationPractice {
    double angle;
    double x;

    // create a constructor method
    public RobotLocationPractice(double angle) {
        this.angle = angle; // allows us to make this property public (call in other classes)
    }

    public double getHeading() {        // normalises the angle (between 180 and -180)
        double angle = this.angle;     // useful for turn angles.
        while (angle > 180) {
            angle -= 360;
        }
        while (angle < -180) {
            angle += 360;
        }
        return angle;
    }

    public void turnRobot(double Δangle) {
        angle += Δangle;
    }


    public void setAngle(double angle) {
        this.angle = angle;
    }

    public double getAngle() {
        return this.angle;
    }


    public double getX() {
        return this.x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void changeX(double Δx) {
        x += Δx;
    }

}


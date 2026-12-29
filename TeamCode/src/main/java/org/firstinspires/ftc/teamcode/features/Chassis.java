package org.firstinspires.ftc.teamcode.features;

import static java.lang.Math.atan2;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Chassis {
    public enum State{BLIND, AIMING}
    public Chassis.State getState(){
        return state;
    }
    private double robotHeading;
    private double current, error;
    public void calculate(Follower follower, double goalX, double goalY){
        double x = follower.pose().x();
        double y = follower.pose().y();

        double dx = goalX - x;
        double dy = goalY - y;

        current = follower.pose().heading();

        double target = atan2(dx, dy);
        error = target - current;
    }
    public double getError() {
        return error;
    }
    private Chassis.State state = Chassis.State.BLIND;
    public void setState(Chassis.State newState){
        state = newState;
    }
    public void update(){
        switch(state){
            case BLIND:
                action(current);
                break;
            case AIMING:
                action(getError());
                break;
        }
    }
    public void action(double getHeading){
        robotHeading = getHeading;
    }
    public double setHeading(){
        return robotHeading;
    }
}

package org.firstinspires.ftc.teamcode.features;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Flywheel {
    private DcMotor leftMotor;
    private DcMotorEx rightMotor;
    private double distanceToGoal, setSpeed;

    public void init(HardwareMap hardwareMap){

        leftMotor = hardwareMap.get(DcMotor.class, "leftMotor");
        rightMotor = hardwareMap.get(DcMotorEx.class, "rightMotor");

        leftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        rightMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        leftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        rightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        leftMotor.setPower(0);
        rightMotor.setPower(0);

    }

    public void calculate(Follower follower, double goalX, double goalY){
        double x = follower.pose().x();
        double y = follower.pose().y();

        double dx = goalX - x;
        double dy = goalY - y;

        distanceToGoal = Math.hypot(dx, dy);
    }

    public double getDistanceToGoal(){
        return distanceToGoal;
    }

    public void setSpeed(){
        setSpeed = Math.pow(0.00107268 * getDistanceToGoal(), 3) + Math.pow(-0.0553192 * getDistanceToGoal(), 2) + (4.13625 * getDistanceToGoal()) + 70.90404;
    }
    public double getSetSpeed(){
        return setSpeed;
    }

}

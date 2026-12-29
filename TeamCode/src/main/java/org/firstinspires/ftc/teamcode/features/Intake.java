package org.firstinspires.ftc.teamcode.features;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Intake {
    public enum State{IDLE, INTAKING, INTAKING_WITH_COLLECTOR, OUTTAKING}

    private DcMotor intake;
    private Servo trigger, collector;
    private State state = State.IDLE;

    public void init(HardwareMap hardwareMap){

        intake = hardwareMap.get(DcMotor.class, "intake");
        trigger = hardwareMap.get(Servo.class, "trigger");
        collector = hardwareMap.get(Servo.class, "collector");

        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        intake.setPower(0);
        trigger.setPosition(0.5);
        collector.setPosition(0.5);

    }
    public void setState(State newState){
        state = newState;
    }

    public State getState(){
        return state;
    }

    public void update(){
        switch(state){
            case IDLE:
                action(0,0.5, 0.5);
            case INTAKING:
                action(1, 0.5, 0.5);
                break;
            case INTAKING_WITH_COLLECTOR:
                action(1, 0.5 , 1);
                break;
            case OUTTAKING:
                action(1, 0, 0.5);
        }
    }

    private void action(double intakePower, double triggerPosition, double collectorPosition){
        intake.setPower(intakePower);
        trigger.setPosition(triggerPosition);
        collector.setPosition(collectorPosition);
    }


}

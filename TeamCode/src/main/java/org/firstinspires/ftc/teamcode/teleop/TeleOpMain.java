package org.firstinspires.ftc.teamcode.teleop;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.constant.Field;
import org.firstinspires.ftc.teamcode.features.Chassis;
import org.firstinspires.ftc.teamcode.features.Flywheel;
import org.firstinspires.ftc.teamcode.features.Intake;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import javax.crypto.spec.OAEPParameterSpec;

@TeleOp
public abstract class TeleOpMain extends OpMode {

    private final Chassis chassis = new Chassis();
    private final Flywheel flywheel = new Flywheel();
    private final Intake intake = new Intake();
    private Follower follower;


    private Field.Alliance activeAlliance;
    private double goalX;
    private double goalY;
    private boolean aimmingAtTopGoal;
    private double driverHeadingDegrees;
    private Pose startingPose;
    private Pose robotPose;


    private final PoseFactory poseFactory = PoseFactory.degrees();

    protected abstract Field.Alliance getAlliance();



    @Override
    public void init(){

        for (LynxModule hub : hardwareMap.getAll(LynxModule.class)) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.AUTO);
        }

        activeAlliance = getAlliance();

        driverHeadingDegrees =
                activeAlliance == Field.Alliance.RED
                        ? Field.RED_DRIVER_HEADING_DEGREES
                        : Field.BLUE_DRIVER_HEADING_DEGREES;

        // Pedro 3: build the follower first.
        follower = Constants.create(hardwareMap);

        if (activeAlliance == Field.Alliance.RED) {
            startingPose = poseFactory.of(
                    Field.RED_START_X,
                    Field.RED_START_Y,
                    Field.RED_START_HEADING_DEGREES
            );
        } else {
            startingPose = poseFactory.of(
                    Field.BLUE_START_X,
                    Field.BLUE_START_Y,
                    Field.BLUE_START_HEADING_DEGREES
            );
        }

        follower.setPose(startingPose);
        robotPose = follower.pose();

    }

    @Override
    public void start(){

    }

    @Override
    public void loop(){
        double setHeading;

        follower.update();
        robotPose = follower.pose();

        if(gamepad1.right_trigger_pressed){
            chassis.setState(Chassis.State.AIMING);
        }else{
            chassis.setState(Chassis.State.BLIND);
        }

        if(gamepad1.left_trigger_pressed){
            intake.setState(Intake.State.INTAKING);
        }else if (gamepad1.left_trigger_pressed && gamepad1.left_bumper){
            intake.setState(Intake.State.INTAKING_WITH_COLLECTOR);
        }else if(gamepad1.left_trigger_pressed && gamepad1.right_bumper){
            intake.setState(Intake.State.OUTTAKING);
        }

        DrivePowers powers = ManualDrive.fieldCentric(
                gamepad1.left_stick_x,
                gamepad1.left_stick_y,
                gamepad1.right_stick_x,
                chassis.setHeading(),
                -driverHeadingDegrees
        );
        ManualDrive.driveOrHold(follower, powers);
        chassis.calculate(follower, goalX, goalY);
        flywheel.calculate(follower, goalX, goalY);



    }
}

package org.firstinspires.ftc.teamcode.teleop;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.constant.Field;

@TeleOp(name = "BLUE TeleOp", group = "23020 Biobuzz TeleOp")
public class Blue extends TeleOpMain {
    @Override
    protected Field.Alliance getAlliance(){
        return Field.Alliance.BLUE;
    }
}

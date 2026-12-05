package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class variables extends OpMode {
    @Override
    public void init() {
        int teamNumber = 2345;
        double motorSpeed = 0.9876;
        boolean clawState = true;

        telemetry.addData("Team Number", teamNumber);
        telemetry.addData( "Motor Speed", motorSpeed);
        telemetry.addData( "Claw State", clawState);
    }

    @Override
    public void loop() {

    }
}

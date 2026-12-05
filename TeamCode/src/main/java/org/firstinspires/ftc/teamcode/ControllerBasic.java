package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class ControllerBasic extends OpMode {
    @Override
    public void init() {
        telemetry.addData("Gamepad", "Practice");

    }

    @Override
    public void loop() {

        double left_x_2 = gamepad1.left_stick_x*2;

        telemetry.addData("x", left_x_2);
        telemetry.addData("y",gamepad1.left_stick_y);
        telemetry.addData("a", gamepad1.a);
    }
}

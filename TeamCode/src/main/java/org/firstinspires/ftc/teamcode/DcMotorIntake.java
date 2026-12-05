package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.mechanisms.TestBench;
import org.firstinspires.ftc.teamcode.mechanisms.TestBench2;

@TeleOp
public class DcMotorIntake extends OpMode {
    TestBench2 bench1 = new TestBench2();
    @Override
    public void init() {
        bench1.init(hardwareMap);
    }

    private boolean lastXState = false;

    @Override
    public void loop() {
        bench1.setMotorZeroBehaviour(DcMotor.ZeroPowerBehavior.BRAKE);
        telemetry.addData("Zero Power Behaviour:", "BRAKE");
        // Update custom position control loop
        bench1.update();

        // Display telemetry diagnostics
        telemetry.addData("Encoder Position", bench1.getEncoderPosition());
        telemetry.addData("Target Position", bench1.getTargetPosition());
        telemetry.addData("Ticks Per Rev", bench1.getTicksPerRev());
        telemetry.addData("Is Busy", bench1.isBusy());

        boolean currentXState = gamepad1.x;
        // 1. Detect the EXACT moment X is pressed down (transition: false -> true)
        if (currentXState && !lastXState) {
            int angle = 135;
            bench1.moveMotorToDistance(angle, true);
        }

        // 2. Detect the EXACT moment X is let go (transition: true -> false)
        else if (!currentXState && lastXState) {
            int angle = 135;
            bench1.moveMotorToDistance(angle, false);
        }

        // 3. Update lastXState so we can check it again in the next loop cycle
        lastXState = currentXState;

        telemetry.update();
    }
}

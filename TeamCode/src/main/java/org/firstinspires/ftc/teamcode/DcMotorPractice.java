package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

import org.firstinspires.ftc.robotcore.internal.camera.delegating.DelegatingCaptureSequence;
import org.firstinspires.ftc.teamcode.mechanisms.TestBench;
import org.firstinspires.ftc.teamcode.mechanisms.TestBench2;

@TeleOp
public class DcMotorPractice extends OpMode {
    TestBench bench = new TestBench();
    TestBench2 bench1 = new TestBench2();
    @Override
    public void init() {
        bench.init(hardwareMap);
        bench1.init(hardwareMap);

    }

    @Override
    public void loop() {
        double right = gamepad1.left_stick_y;
        bench.setMotorSpeed(right);
        bench1.setMotorSpeed(right);
        telemetry.addData("Motor Revs", bench.getMotorRevs());
        if (gamepad1.a) {
            bench.setMotorZeroBehaviour(DcMotor.ZeroPowerBehavior.BRAKE);
            bench1.setMotorZeroBehaviour(DcMotor.ZeroPowerBehavior.BRAKE);
            telemetry.addData("Zero Power Behaviour:", "BRAKE");
        }
        else if (gamepad1.b){
            bench.setMotorZeroBehaviour((DcMotor.ZeroPowerBehavior.FLOAT));
            bench1.setMotorZeroBehaviour((DcMotor.ZeroPowerBehavior.FLOAT));
                telemetry.addData("Zero Power Behaviour:", "FLOAT");
            }
    }
}






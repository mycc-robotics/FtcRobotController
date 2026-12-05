package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestBench {
    private DcMotor rightFront;

    private double ticksPerRev;

    public void init(HardwareMap hwMap) {

        rightFront = hwMap.get(DcMotor.class, "rightFront");
        rightFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = rightFront.getMotorType().getTicksPerRev();
        rightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        }

    public void setMotorSpeed(double speed){
        rightFront.setPower(speed);
    }
    public double getMotorRevs() {
        return rightFront.getCurrentPosition() / ticksPerRev;

    }
    public void setMotorZeroBehaviour(DcMotor.ZeroPowerBehavior zeroBehaviour) {
        rightFront.setZeroPowerBehavior(zeroBehaviour);
    }
}
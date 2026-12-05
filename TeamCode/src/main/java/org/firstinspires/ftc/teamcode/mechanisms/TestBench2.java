package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class TestBench2 {
    private DcMotor leftFront;
    private double ticksPerRev;
    private int targetPosition = 0;
    private boolean isMoving = false;

    public void init(HardwareMap hwMap) {
        leftFront = hwMap.get(DcMotor.class, "leftFront");
        leftFront.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftFront.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        ticksPerRev = leftFront.getMotorType().getTicksPerRev();
        leftFront.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setMotorSpeed(double speed) {
        leftFront.setPower(speed);
    }

    public double getMotorRevs() {
        return leftFront.getCurrentPosition() / ticksPerRev;
    }

    public void setMotorZeroBehaviour(DcMotor.ZeroPowerBehavior zeroBehaviour) {
        leftFront.setZeroPowerBehavior(zeroBehaviour);
    }

    public int getEncoderPosition() {
        return leftFront.getCurrentPosition();
    }

    public int getTargetPosition() {
        return targetPosition;
    }

    public boolean isBusy() {
        return isMoving;
    }

    public double getTicksPerRev() {
        return ticksPerRev;
    }

    public void moveMotorToDistance(int angle, boolean direct) {
        int targetTicks = (int) (((double) angle / 360) * ticksPerRev);
        int currentPos = leftFront.getCurrentPosition();

        if (direct) {
            targetPosition = currentPos + targetTicks;
        } else {
            targetPosition = currentPos - targetTicks;
        }
        isMoving = true;
    }

    // Custom position control loop running in TeleOp loop()
    public void update() {
        if (isMoving) {
            int currentPos = leftFront.getCurrentPosition();
            int error = targetPosition - currentPos;

            // Stop within 10 ticks tolerance
            if (Math.abs(error) < 10) {
                leftFront.setPower(0.0);
                isMoving = false;
            } else {
                // Inverted power mapping discovered from hardware testing:
                // error > 0 requires negative power to count up; error < 0 requires positive power to count down
                if (error > 0) {
                    leftFront.setPower(-0.3);
                } else {
                    leftFront.setPower(0.3);
                }
            }
        }
    }
}

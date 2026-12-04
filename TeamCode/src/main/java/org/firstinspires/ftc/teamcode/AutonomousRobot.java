package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class AutonomousRobot extends Robot {
    AutonomousRobot(HardwareMap hardwareMap, Telemetry telemetry, Gamepad gamepad) {
        super(hardwareMap, telemetry, gamepad);
    }

    private void haltDriveMotors()
    {
        frontLeftMotor.setPower(0.0);
        backLeftMotor.setPower(0.0);
        frontRightMotor.setPower(0.0);
        backRightMotor.setPower(0.0);
    }
    private void driveForward()
    {
        frontLeftMotor.setPower(0.5);
        backLeftMotor.setPower(0.5);
        frontRightMotor.setPower(0.5);
        backRightMotor.setPower(0.5);
    }

    private void reverseOnward()
    {
        frontLeftMotor.setPower(-1.0);
        backLeftMotor.setPower(-1.0);
        frontRightMotor.setPower(-1.0);
        backRightMotor.setPower(-1.0);
    }

    private void turnLeft()
    {
        frontLeftMotor.setPower(-1.0);
        backLeftMotor.setPower(-1.0);
        frontRightMotor.setPower(1.0);
        backRightMotor.setPower(1.0);
        sleep(405);

    }

    private void turnRight()
    {
        frontLeftMotor.setPower(1.0);
        backLeftMotor.setPower(1.0);
        frontRightMotor.setPower(-1.0);
        backRightMotor.setPower(-1.0);
        sleep(405);
    }

    private void goLeft()
    {
        frontLeftMotor.setPower(-0.7);
        backLeftMotor.setPower(0.7);
        frontRightMotor.setPower(0.7);
        backRightMotor.setPower(-0.7);
    }

    private void goRight()
    {
        frontLeftMotor.setPower(1.0);
        backLeftMotor.setPower(-1.0);
        frontRightMotor.setPower(-1.0);
        backRightMotor.setPower(1.0);
    }

    private void shoot()
    {
        shooter.setVelocity(1600);
        kicker.setPower(-0.7);
        sleep(1000);
        blocker.setPosition(1.0);
        transfer.setPower(-1.0);
        sleep(7000);
        kicker.setPower(0.0);
        shooter.setVelocity(0);
        blocker.setPosition(0.6);
        transfer.setPower(0.0);
    }
}

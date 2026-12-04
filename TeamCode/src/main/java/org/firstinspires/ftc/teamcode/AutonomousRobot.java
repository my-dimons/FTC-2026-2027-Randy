package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import static org.firstinspires.ftc.teamcode.Constants.*;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class AutonomousRobot extends LinearOpMode {

    public Robot robot;

    public AutonomousRobot() {
        robot = new Robot(hardwareMap, telemetry, gamepad1);
    }

    @Override
    public void runOpMode() throws InterruptedException {

    }

    public void haltDriveMotors()
    {
        robot.mecanumDrive.driveRobotCentric(1, 0, 0, 0);
    }
    public void driveForward(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, 0.5, 0, 0);
    }

    public void reverseOnward(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, -1, 0, 0);
    }

    public void turnLeft(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, 0, 0, 1);
        sleep(405);
    }

    public void turnRight(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, 0, 0, -1);
        sleep(405);
    }

    public void goLeft(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, 0, -1, 0);

    }

    public void goRight(double driveSpeed)
    {
        robot.mecanumDrive.driveRobotCentric(driveSpeed, 0, 1, 0);
    }

    public void shoot()
    {
        robot.setShooterState(ShooterStates.CHARGING);
        sleep(8000);
        robot.setShooterState(ShooterStates.SHOOTING);
    }
}

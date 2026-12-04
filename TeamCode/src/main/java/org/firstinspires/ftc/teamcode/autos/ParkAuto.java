package org.firstinspires.ftc.teamcode.autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.AutonomousRobot;
import static org.firstinspires.ftc.teamcode.Constants.*;

@Autonomous(name = "AUTO: Shoot Twice")
public class ParkAuto extends LinearOpMode {
    public void runOpMode() throws InterruptedException {
        AutonomousRobot robot = new AutonomousRobot();

        robot.shoot();
        robot.turnLeft(DEFAULT_DRIVE_SPEED);
        robot.haltDriveMotors();
        sleep(1000);
        robot.goLeft(DEFAULT_DRIVE_SPEED);
        sleep(1000);
        robot.haltDriveMotors();
        sleep(1000);
        robot.driveForward(DEFAULT_DRIVE_SPEED);
        sleep(1700);
        robot.haltDriveMotors();
        sleep(1200);
        robot.reverseOnward(DEFAULT_DRIVE_SPEED);
        sleep(770);
        robot.haltDriveMotors();
        sleep(1000);
        robot.turnRight(DEFAULT_DRIVE_SPEED);
        robot.haltDriveMotors();
        sleep(300);
        robot.reverseOnward(DEFAULT_DRIVE_SPEED);
        sleep(300);
        robot.haltDriveMotors();
        sleep(200);
        robot.shoot();

        robot.turnLeft(DEFAULT_DRIVE_SPEED);
        robot.haltDriveMotors();
        sleep(1000);
        robot.goLeft(DEFAULT_DRIVE_SPEED);
        sleep(1000);
        robot.haltDriveMotors();
        sleep(1000);
        robot.driveForward(DEFAULT_DRIVE_SPEED);
        sleep(1400);
        robot.haltDriveMotors();
        sleep(1200);
        robot.goRight(DEFAULT_DRIVE_SPEED);
        sleep(1800);
        robot.haltDriveMotors();
        sleep(1500);
        robot.driveForward(DEFAULT_DRIVE_SPEED);
        sleep(700);
        robot.haltDriveMotors();
        sleep(1200);
        robot.goRight(DEFAULT_DRIVE_SPEED);
        sleep(300);
        robot.haltDriveMotors();


//        goRight();
//        sleep(1900);
//        haltDriveMotors();
//        sleep(1500);
//        driveForward();
//        sleep(600);
//        haltDriveMotors();


//        driveForward();
//        sleep(500);
//        haltDriveMotors();
//        sleep(500);
//        turnRight();
//        haltDriveMotors();
//        sleep(500);
//        turnLeft();
//        haltDriveMotors();
//        sleep(500);
//        reverseOnward();
//        sleep(500);
//        haltDriveMotors();
//        sleep(500);
//        goRight();
//        sleep(500);
//        haltDriveMotors();
//        sleep(500);
//        goLeft();
//        sleep(500);
//        haltDriveMotors();
    }
}
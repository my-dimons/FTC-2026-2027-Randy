package org.firstinspires.ftc.teamcode.autos;

import static org.firstinspires.ftc.teamcode.Constants.*;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.AutonomousRobot;

@Autonomous(name = "AUTO: no shoot")
    public class NoShootAuto extends LinearOpMode {
        public void runOpMode() throws InterruptedException {
            AutonomousRobot robot = new AutonomousRobot();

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
            sleep(1900);
            robot.haltDriveMotors();
            sleep(1500);
            robot.driveForward(DEFAULT_DRIVE_SPEED);
            sleep(600);
            robot.haltDriveMotors();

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
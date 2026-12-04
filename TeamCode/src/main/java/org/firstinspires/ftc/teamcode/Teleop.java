package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.Servo;

import static org.firstinspires.ftc.teamcode.Constants.*;

@TeleOp(name = "Teleop")
public class Teleop extends OpMode {
    // Declare our motors
    // Make sure your ID's match your configuration
    Robot robot;

    // Flywheel PID
    double flywheelP = 170;
    double flywheelI = 0.0;
    double flywheelD = 0.0;
    double flywheelF = 11.3;

    double flywheelTargetVelocityRPM = DEFAULT_FLYWHEEL_TARGET_VELOCITY_RPM;

    double kickerTimeoutTimer = 0.0;

    @Override
    public void init() {
        robot.flywheel.setVelocityPIDFCoefficients(flywheelP, flywheelI, flywheelD, flywheelF);
        robot = new Robot(hardwareMap, telemetry, gamepad1);
    }

    @Override
    public void loop() {
        //------------------------------------------------------------------------------------------------
        // Controller Input
        //------------------------------------------------------------------------------------------------

        // full motor reverse for spitting out balls
        if (gamepad1.back) {
            robot.fullMotorReverse();
        } else {
            // Intake states
            if (gamepad1.right_trigger >= TRIGGER_THRESHOLD) {
                robot.intakeState = IntakeStates.OUTTAKING;
            } else if (gamepad1.left_trigger >= TRIGGER_THRESHOLD) {
                robot.intakeState = IntakeStates.INTAKING;
            } else {
                robot.intakeState = IntakeStates.IDLE;
            }

            // If the flywheel velocity is at target velocity then turn on kicker and open blocker,
            // otherwise if it has been more than KICKER_TIMEOUT_SECONDS since the blocker was open, turn off the kicker (To prevent jamming)
            if (gamepad1.a) {
                boolean atFlywheelVelocity = Math.abs(robot.flywheel.getVelocity() - flywheelTargetVelocityRPM) <= FLYWHEEL_RPM_TOLERANCE;
                if (atFlywheelVelocity) {
                    robot.kicker.setPower(KICKER_POWER_SHOOTING);
                    robot.blocker.setPosition(BLOCKER_OPEN_POSITION);
                    kickerTimeoutTimer = getRuntime();
                }
            } else {
                robot.blocker.setPosition(BLOCKER_CLOSED_POSITION);
                if (getRuntime() > (kickerTimeoutTimer + KICKER_TIMEOUT_SECONDS)) {
                    robot.kicker.setPower(0.0);
                }
            }

        }

        //------------------------------------------------------------------------------------------------
        // Update Subsystems
        //------------------------------------------------------------------------------------------------

        robot.handleIntakeStates();

        robot.flywheel.setVelocity(flywheelTargetVelocityRPM);
        robot.transfer.setPower(TRANSFER_IN_POWER);

        // Field centric drive
        robot.mecanumDrive.driveFieldCentric(robot.imu,
                MecanumDrive.getSpeedMultiplier(
                        gamepad1.right_bumper,
                        SLOW_MODE_DRIVE_SPEED,
                        DEFAULT_DRIVE_SPEED));

        //------------------------------------------------------------------------------------------------
        // Telemetry
        //------------------------------------------------------------------------------------------------

        telemetry.addData("yaw", robot.getRobotHeading());
        telemetry.addData("RPM", robot.flywheel.getVelocity());
        telemetry.addData("Target RPM", flywheelTargetVelocityRPM);
        telemetry.addData("BlockerPos", robot.blocker.getPosition());
        telemetry.addData("flywheelP x ", flywheelP);
        telemetry.addData("flywheelD y ", flywheelD);
        telemetry.addData("flywheelF b ", flywheelF);

        telemetry.update();
    }
}

            /* PID TUNING (CODE FOR LATER)

        double increment = 0.1;
                // Track previous D-pad states so holding the button doesn't rapidly spam changes
        boolean prevDpadUp = false;
        boolean prevDpadDown = false;



                // Detect single button presses (rising edge) for D-pad Up and Down
                boolean dpadUpPressed = gamepad1.dpad_up && !prevDpadUp;
                boolean dpadDownPressed = gamepad1.dpad_down && !prevDpadDown;

                // Update previous states for the next loop iteration
                prevDpadUp = gamepad1.dpad_up;
                prevDpadDown = gamepad1.dpad_down;

                // Determine direction (+1 for up, -1 for down, 0 for neither)
                int direction = 0;
                if (dpadUpPressed) {
                    direction = 1;
                } else if (dpadDownPressed) {
                    direction = -1;
                }

                // Apply changes only when D-pad Up or Down is newly pressed
                if (direction != 0) {
                    // If X is pressed, change flywheelP values by the increment
                    if (gamepad1.x) {
                        flywheelP += direction * increment;
                    } else if (gamepad1.right_bumper) {
                        flywheelTargetVelocityRPM += increment * direction;
                    }
                    // If Y is pressed, change flywheelD values by the increment
                    else if (gamepad1.y) {
                        flywheelD += direction * increment;
                    }
                    // If B is pressed, change flywheelF values by the increment
                    else if (gamepad1.b) {
                        flywheelF += direction * increment;
                    }
                    // If Left Bumper is pressed, change increment by an order of magnitude (x10 or /10)
                    else if (gamepad1.left_bumper) {
                        if (direction > 0) {
                            increment *= 10.0;
                        } else {
                            increment /= 10.0;
                        }
                    }
                    flywheel.setVelocityPIDFCoefficients(flywheelP, 0, flywheelD, flywheelF);
                }
             */
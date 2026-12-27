package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Main TeleOp")
public class MainTeleOp extends OpMode {
    private Robot robot;

    private final double intakePowerIn = 1.0;
    private final double intakePowerReverse = -1.0;
    private final double turretSpeed = 2800;
    private final double shooterSpeed = 2800;
    private final double turretStep = 1;
    private int cellTarget = 4;

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(Robot.lastPose);
    }

    @Override
    public void loop() {
        robot.follower.update();
        robot.drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        if (gamepad1.right_bumper) {
            robot.intake.intake(intakePowerIn);
        } else if (gamepad1.left_bumper) {
            robot.intake.intake(intakePowerReverse);
        } else {
            robot.intake.stop();
        }


        if (gamepad2.b) {
            robot.outtake.stop();
        } else if (gamepad2.right_bumper || robot.outtake.isRunning) {
            if (cellTarget == 4){ // no cell picked yet, so use the normal speed
                robot.outtake.start(shooterSpeed);
            } else {
                robot.outtake.start(robot.findShooterVelocity(robot.cellCoordinates[cellTarget]));
            }
        }


        if (gamepad2.dpad_up) {
            robot.turret.lock(robot.cellCoordinates[0]);
            cellTarget = 0;
        }
        if (gamepad2.dpad_down) {
            robot.turret.lock(robot.cellCoordinates[1]);
            cellTarget = 1;
        }
        if (gamepad2.dpad_right) {
            robot.turret.lock(robot.cellCoordinates[2]);
            cellTarget = 2;
        }
        if (gamepad2.dpad_left) {
            robot.turret.lock(robot.cellCoordinates[3]);
            cellTarget = 3;
        }

        if (gamepad2.left_bumper) {
            robot.turret.rotateTo(robot.turret.angle - turretStep);
        } else if (gamepad2.a) {
            robot.turret.rotateTo(robot.turret.angle + turretStep);
        }
    }
}
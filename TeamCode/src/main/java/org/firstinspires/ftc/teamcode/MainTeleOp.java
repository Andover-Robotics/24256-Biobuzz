package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;

@TeleOp(name = "Main TeleOp")
public class MainTeleOp extends OpMode {
    private Robot robot;
    private FlowerIntake flowerIntake;
    private boolean prevSquare = false;
    private final double intakePowerIn = 1.0;
    private final double intakePowerReverse = -1.0;
    private final double shooterSpeed = 1633; // 3500 RPM. 2800 is the motor's max
    private int cellTarget = 4;
    private boolean isAiming = false;

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(Robot.lastPose);
        flowerIntake = new FlowerIntake(this);
    }

    @Override
    public void loop() {
        robot.follower.update();
        if (gamepad1.x) robot.follower.setPose(PoseFactory.degrees().of(59, 10.8, 270));
        if (gamepad1.b) robot.follower.setPose(PoseFactory.degrees().of(85, 133.2, 90));
        if (gamepad1.right_bumper) {
            robot.intake.intake(intakePowerIn);
        }
        else if (gamepad1.left_bumper) {
            robot.intake.intake(intakePowerReverse);
        }
        else {
            robot.intake.stop();
        }


        if (gamepad2.square && !prevSquare) {
            flowerIntake.toggle();
        }
        prevSquare = gamepad2.square;

        if (gamepad2.right_bumper) {
            if (cellTarget == 4) {
                robot.outtake.start(shooterSpeed);
            }
            else {
                robot.outtake.start(robot.findShooterVelocity(robot.cellCoordinates[cellTarget]));
            }
        }
        else {
            robot.outtake.stop();
        }

        isAiming = false;
        if (gamepad2.dpad_up) {
            cellTarget = 0;
            isAiming = true;
        }
        if (gamepad2.dpad_down) {
            cellTarget = 1;
            isAiming = true;
        }
        if (gamepad2.dpad_right) {
            cellTarget = 2;
            isAiming = true;
        }
        if (gamepad2.dpad_left) {
            cellTarget = 3;
            isAiming = true;
        }

        if (isAiming == true) {
            if (!robot.follower.holding()) {
                robot.drivetrain.moveRobot(0, 0, 0);
                robot.aim(robot.cellCoordinates[cellTarget]);
            }
        } else {
            if (robot.follower.holding()) {
                robot.follower.stop();
            }
            robot.drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }
    }
}
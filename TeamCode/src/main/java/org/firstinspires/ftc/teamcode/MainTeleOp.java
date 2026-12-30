package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;

@TeleOp(name = "Main TeleOp")
public class MainTeleOp extends OpMode {
    private Robot robot;
    private FlowerIntake flowerIntake;
    private boolean prevSquare = false;
    private final double intakePowerIn = 1.0;
    private final double intakePowerReverse = -1.0;
    private final double shooterSpeed = 1400;
    private int cellTarget = 4;
    private boolean isAiming = false;
    private Command shooterCommand;

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(Robot.lastPose);
        flowerIntake = new FlowerIntake(this);
        shooterCommand = robot.outtake.start(shooterSpeed);
        isAiming = false;
    }

    @Override
    public void loop() {
        robot.follower.update();
        if (gamepad1.x) robot.follower.setPose(PoseFactory.degrees().of(59, 10.8, 270));
        if (gamepad1.b) robot.follower.setPose(PoseFactory.degrees().of(85, 133.2, 90));
        if (gamepad1.right_bumper) {
            robot.intake.intake(intakePowerIn);
        } else if (gamepad1.left_bumper) {
            robot.intake.intake(intakePowerReverse);
        } else {
            robot.intake.stop();
        }


        if (gamepad1.square && !prevSquare) {
            flowerIntake.toggle();
        }
        prevSquare = gamepad2.square;

        if (gamepad2.right_bumper || robot.outtake.isRunning) {
            if (!(cellTarget == 4)) {
                shooterCommand = robot.outtake.start(robot.findShooterVelocity(robot.cellCoordinates[cellTarget]));
            }
            if (!Scheduler.isScheduled(shooterCommand)){
                Scheduler.schedule(shooterCommand);
            }
        } else {
          robot.outtake.stop();
        }

        if (gamepad2.dpad_up) {
            cellTarget = 0;
            isAiming = true;
        } else if (gamepad2.dpad_down) {
            cellTarget = 1;
            isAiming = true;
        } else if (gamepad2.dpad_right) {
            cellTarget = 2;
            isAiming = true;
        } else if (gamepad2.dpad_left) {
            cellTarget = 3;
            isAiming = true;
        } else {
            cellTarget = 4;
            isAiming = false;
        }

        if (isAiming) {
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

        Scheduler.execute();
    }
}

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
    private final double turretSpeed = 2800;
    private final double shooterSpeed = 2800;
    private final double turretStep = 1;
    private int cellTarget = 4;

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
        robot.drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        if (gamepad1.right_bumper) {
            robot.intake.intake(intakePowerIn);
        } else if (gamepad1.left_bumper) {
            robot.intake.intake(intakePowerReverse);
        } else {
            robot.intake.stop();
        }


        if (gamepad2.square && !prevSquare) {
            flowerIntake.toggle();
        }
        prevSquare = gamepad2.square;

        if (gamepad2.b) {
            robot.outtake.stop();
        } else if (gamepad2.right_bumper || robot.outtake.isRunning) {
            if (cellTarget == 4){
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

        if (cellTarget != 4) robot.turret.lock(robot.cellCoordinates[cellTarget]);

        if (gamepad2.left_bumper) {
            cellTarget = 4;
            robot.turret.rotateTo(robot.turret.angle - turretStep);
        } else if (gamepad2.a) {
            cellTarget = 4;
            robot.turret.rotateTo(robot.turret.angle + turretStep);
        }
    }
}
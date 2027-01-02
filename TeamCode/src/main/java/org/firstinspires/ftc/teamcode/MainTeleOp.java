package org.firstinspires.ftc.teamcode;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@Config
@TeleOp(name = "Main TeleOp")
public class MainTeleOp extends OpMode {
    private Robot robot;
    private final double intakePowerIn = 1.0;
    private final double intakePowerReverse = -1.0;
    private int cellTarget = 0;
    public double toTPS(double RPM){
        return (RPM * 28) / 60;
    }
    public double toRPM(double TPS){
        return (TPS * 60) / 28;

    }

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(Robot.lastPose);
    }

    @Override
    public void loop() {
        robot.follower.update();
        if (gamepad1.dpad_left) robot.follower.setPose(PoseFactory.degrees().of(59, 10.8, 270)); // red spot a
        if (gamepad1.dpad_right) robot.follower.setPose(PoseFactory.degrees().of(85, 133.2, 90)); // blue spot a
        if (gamepad1.dpad_up) robot.follower.setPose(PoseFactory.degrees().of(36, 10.8, 270)); // red spot b
        if (gamepad1.dpad_down) robot.follower.setPose(PoseFactory.degrees().of(108, 133.2, 90)); // blue spot b
        if (gamepad1.right_bumper) {
            robot.intake.intake(intakePowerIn);
        } else if (gamepad1.left_bumper) {
            robot.intake.intake(intakePowerReverse);
        } else {
            robot.intake.stop();
        }


        if (gamepad1.squareWasPressed()) {
            robot.flowerIntake.toggle();
        }

        if (gamepad2.yWasPressed()){
            robot.outtake.toggleGate();
        }

        if (gamepad2.rightBumperWasPressed()) {
            cellTarget = robot.cellForArea();
        }

        if (gamepad2.right_bumper) {
            robot.outtake.outtake(robot.findShooterVelocity(robot.cellCoordinates[cellTarget]));
            if (!robot.follower.holding()) {
                robot.drivetrain.moveRobot(0, 0, 0);
                robot.aim(robot.cellCoordinates[cellTarget]);
            }
        } else {
            robot.outtake.stop();
            if (robot.follower.holding()) {
                robot.follower.stop();
            }
            robot.drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }
        telemetry.addData("motor powerr", robot.outtake.ballMotor.getPower());
        telemetry.addData("Target RPM", toRPM(robot.outtake.targetSpeed));
        telemetry.addData("Cell", cellTarget + 1);
        telemetry.addData("X", robot.follower.pose().x());
        telemetry.addData("Y", robot.follower.pose().y());
        telemetry.addData("Current RPM", toRPM(robot.outtake.ballMotor.getVelocity()));
        telemetry.addData("Current kP", Outtake.kP);
        telemetry.addData("Current kF", Outtake.kF);
        telemetry.update();
    }
}
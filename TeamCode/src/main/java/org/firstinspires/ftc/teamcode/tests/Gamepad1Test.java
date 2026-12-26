package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp (name = "Gamepad1 Test", group = "testing")
public class Gamepad1Test extends OpMode {
    private Intake intake;                          //Gamepad1Test includes both Intake and Drivetrain Test files
    private Drivetrain drivetrain;

    @Override
    public void init() {
        this.intake = new Intake(this);
        this.drivetrain = new Drivetrain(this);
    }

    @Override
    public void loop() {
      drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        if (gamepad1.square) {
            intake.intake();
        } else {
            intake.stop();
        }

        telemetry.addData("intake power", intake.ballMotorOne.getPower());
        telemetry.addData("intake speed", intake.ballMotorOne.getVelocity());
        telemetry.addData("jam", jam);
        telemetry.addData("intake running", intake.isRunning);
        telemetry.update();
    }
}

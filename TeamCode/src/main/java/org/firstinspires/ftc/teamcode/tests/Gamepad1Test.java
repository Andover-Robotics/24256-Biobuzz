package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp (name = "Gamepad1 Test", group = "testing")
public class Gamepad1Test extends OpMode {
    private Intake intake;                          //Gamepad1Test includes both Intake and Drivetrain Test files
    private Drivetrain drivetrain;
    private double intakeJamTime = 0;
    private boolean jam = false;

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

        
        boolean jammed = false;
        double[] actualIntakeSpeed = {
                intake.ballMotorOne.getVelocity(),
                intake.ballMotorTwo.getVelocity()
        };

        double[] expectedIntakeSpeed = {
                2800*(intake.ballMotorOne.getPower()),
                2800*(intake.ballMotorTwo.getPower())
        };

        for (int i = 0 ; i < 2; i++) {
            jammed = true;
            if (expectedIntakeSpeed[i] != actualIntakeSpeed[i]){
                intakeJamTime += 0.0125;
            }
        }
        if (intakeJamTime > 1){
            jam = true;
        } else if (!jammed){
            intakeJamTime = 0;
        }
        if (jam = true){
            intake.intake(-0.6);
        }

        telemetry.addData("intake power", intake.ballMotorOne.getPower());
        telemetry.addData("intake speed", intake.ballMotorOne.getVelocity());
        telemetry.addData("jam", jam);
        telemetry.addData("intake running", intake.isRunning);
        telemetry.update();
    }
}

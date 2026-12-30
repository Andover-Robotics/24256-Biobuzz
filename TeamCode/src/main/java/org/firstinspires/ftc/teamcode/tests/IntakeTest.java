package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

@TeleOp (name = "Intake Test", group = "testing")
public class IntakeTest extends OpMode {
    private Intake intake;
    private double intakeJamTime = 0;
    private boolean jam = false;

    @Override
    public void init() {
        this.intake = new Intake(this);
    }

    @Override
    public void loop() {
        if (gamepad2.square) {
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
            if (Math.abs(expectedIntakeSpeed[i] - actualIntakeSpeed[i]) > 500){
                intakeJamTime += 0.0125;
            }
        }

        if (intakeJamTime > 1){
            jam = true;
        } else if (!jammed){
            intakeJamTime = 0;
        }
        jammed = false;

        // jam handling is 2 hard i dont wanna do it rn
        // will finish one day
        
        telemetry.addData("intake power", intake.ballMotorOne.getPower());
        telemetry.addData("intake running", intake.isRunning);
        telemetry.addData("intake speed", intake.ballMotorOne.getVelocity());
        telemetry.addData("jam", jam);

        telemetry.update();
    }
}

package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

@TeleOp (name = "Intake Test", group = "testing")
public class IntakeTest extends OpMode {
    private Intake intake;
    private boolean toggle = true;
    private boolean prevX = false;
    private boolean prevSq = false;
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
        /*
        if (!toggle){
          if (gamepad2.left_trigger > 0.1 && gamepad2.right_trigger < 0.1){
            intake.intake(gamepad2.right_trigger);
          } else{
            intake.stop();
          }
        } else if (gamepad2.x && !prevX){
          intake.toggle();
        }

        if (gamepad2.square && !prevSq){
          toggle = !toggle;
        }

        prevX = gamepad2.x;
        prevSq = gamepad2.square;
        ______________________________________________
        */

        /* double[] actualIntakeSpeed = {
                intake.ballMotorOne.getVelocity(),
                intake.ballMotorTwo.getVelocity()
        };

        double[] expectedIntakeSpeed = {
                2800*(intake.ballMotorOne.getPower()),
                2800*(intake.ballMotorTwo.getPower())
        };

        for (int i = 0 ; i < 2; i++) {
            if (expectedIntakeSpeed[i] != actualIntakeSpeed[i]){
                intakeJamTime += 0.0125;
            }
        }
        if (intakeJamTime > 1){
            jam = true;
        } 
        */

        telemetry.addData("intake power", intake.ballMotorOne.getPower());
        telemetry.addData("toggle mode", intake.isRunning);
        telemetry.addData("intake speed", intake.ballMotorOne.getVelocity());
        telemetry.addData("jam", jam);

        telemetry.update();
    }
}

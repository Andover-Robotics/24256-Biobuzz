package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

@TeleOp (name = "Intake Test", group = "testing")
public class IntakeTest extends OpMode {
    private Intake intake;
    private boolean toggle = true;
    private boolean prevX = false;
    private boolean prevSq = false;

    @Override
    public void init() {
        this.intake = new Intake(this);
    }

    @Override
    public void loop() {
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
    }
}

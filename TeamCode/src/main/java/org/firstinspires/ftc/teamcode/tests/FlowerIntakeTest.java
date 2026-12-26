package org.firstinspires.ftc.teamcode.tests;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;

@TeleOp (name = "Flower Intake Test", group = "testing")
public class FlowerIntakeTest extends OpMode {
    private FlowerIntake flowerIntake;
    private boolean prevSq;

    @Override
    public void init(){
        this.flowerIntake = new FlowerIntake(this);
        prevSq = false;
    }

    @Override
    public void loop() {
        if(gamepad2.square && !prevSq){
            flowerIntake.toggle();
        }
        prevSq = gamepad2.square;

        boolean isOpen = false;
        telemetry.addData("isOpen", isOpen);
        telemetry.update();
        updateTelemetry(telemetry);
    }

    @Override
    public void updateTelemetry(Telemetry telemetry) {
        super.updateTelemetry(telemetry);
        telemetry.addData("servo position", flowerIntake.flowerServo1.getPosition());
        telemetry.addData("servo position", flowerIntake.flowerServo2.getPosition());

        telemetry.update();
    }
  }
}

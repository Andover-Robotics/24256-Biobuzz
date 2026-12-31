package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;

@Config
@TeleOp(name = "Gamepad 2 Test", group = "testing")
public class Gamepad2Test extends OpMode {
    private Outtake outtake;
    private FlowerIntake flowerIntake;
    private boolean prevSq;

    public static double TARGET_RPM = 3000; //3000 RPM = 1400TPS WE DID IN THE OUTTAKE.JAVA FOR TOGGLE
    public double currentTPS = 0;
    public double toTPS(double RPM){
        return (RPM * 28) / 60;
    }
    public double toRPM(double TPS){
        return (TPS * 60) / 28;
    }
    @Override
    public void init() {
        this.outtake = new Outtake(this);
        this.flowerIntake = new FlowerIntake(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        this.prevSq = false;
    }

    @Override
    public void loop() {
        if (gamepad2.right_bumper) {
            outtake.outtake(toTPS(TARGET_RPM));
        } else {
            outtake.stop();
            telemetry.addLine("STOPPED THE OUTTAKE");
        }
        if (gamepad2.yWasPressed()) outtake.toggleGate();
        if (gamepad2.square && !prevSq){
          flowerIntake.toggle();
          telemetry.addLine("FLOWER INTAKE TOGGLED");
        }
        prevSq = gamepad2.square;
        currentTPS = outtake.ballMotor.getVelocity();
        telemetry.addData("Target RPM", TARGET_RPM);
        telemetry.addData("Current RPM", toRPM(currentTPS));
        telemetry.addData("Support RPM", toRPM(outtake.ballMotorSupport.getVelocity()));
        telemetry.addData("Current kP", Outtake.kP);
        telemetry.addData("Current kF", Outtake.kF);
        telemetry.addData("Flower Intake Open", flowerIntake.isOpen);
        telemetry.update();
    }
}

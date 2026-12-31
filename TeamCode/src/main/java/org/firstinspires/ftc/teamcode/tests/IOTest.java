package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Intake;

@Config
@TeleOp(name = "I/O Test", group = "testing")
public class IOTest extends OpMode {
    private Outtake outtake;
    private Intake intake;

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
        this.intake = new Intake(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        if (gamepad1.right_trigger > 0.1) {
          telemetry.addLine("OUTTAKE RUNNING");
            outtake.outtake(toTPS(TARGET_RPM));
        } else {
            outtake.stop();
            telemetry.addLine("OUTTAKE STOPPED");
        }
        if (gamepad1.yWasPressed()) outtake.toggleGate();
        if (gamepad1.right_bumper) {
            telemetry.addLine("INTAKE RUNNING");
            intake.intake();
        } else {
            intake.stop();
            telemetry.addLine("INTAKE STOPPED");
        }
        currentTPS = outtake.ballMotor.getVelocity();
        telemetry.addData("Target RPM", TARGET_RPM);
        telemetry.addData("Current RPM", toRPM(currentTPS));
        telemetry.addData("Support RPM", toRPM(outtake.ballMotorSupport.getVelocity()));
        telemetry.addData("Current kP", Outtake.kP);
        telemetry.addData("Current kF", Outtake.kF);
        telemetry.addData("Intake Power", intake.ballMotorOne.getPower());
        telemetry.addData("Intake Speed", toRPM(intake.ballMotorOne.getVelocity()));
        telemetry.update();

    }
}

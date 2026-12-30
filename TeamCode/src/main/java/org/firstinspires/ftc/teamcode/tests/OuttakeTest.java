package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

@Config
@TeleOp(name = "Outtake Test", group = "testing")
public class OuttakeTest extends OpMode {
    private Outtake outtake;
    private Command shootCommand;
    public static double TARGET_RPM = 3500; //3000 RPM = 1400TPS WE DID IN THE OUTTAKE.JAVA FOR TOGGLE
    public double currentTPS = 0;
    public double toTPS(double RPM){
        return (RPM * 28) / 60;
    }
    public double toRPM(double TPS){
        return (TPS * 60) / 28;

    }
    @Override
    public void init() {
        Scheduler.reset();
        this.outtake = new Outtake(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        shootCommand = outtake.start(toTPS(TARGET_RPM));
        outtake.stop();
    }

    @Override
    public void loop() {
        if (gamepad1.right_bumper) {
            if (!Scheduler.isScheduled(shootCommand)){
              Scheduler.schedule(shootCommand);
            }
            telemetry.addLine("OUTTAKE RUNNING");
        } else {
            Scheduler.cancel(shootCommand);
            telemetry.addLine("STOPPED THE OUTTAKE");
        }
        Scheduler.execute();
        currentTPS = outtake.ballMotor.getVelocity();
        telemetry.addData("motor powerr", outtake.ballMotor.getPower());
        telemetry.addData("Target RPM", TARGET_RPM);
        telemetry.addData("Current RPM", toRPM(currentTPS));
        telemetry.addData("Support RPM", toRPM(outtake.ballMotorSupport.getVelocity()));
        telemetry.addData("Current kP", Outtake.kP);
        telemetry.addData("Current kF", Outtake.kF);
        telemetry.update();
    }
}

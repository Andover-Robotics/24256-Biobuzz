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
    private boolean prevBumper = false;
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
        outtake.stop();
    }

    @Override
    public void loop() {
        boolean bumper = gamepad1.right_bumper;
        if (bumper && !prevBumper) {
            shootCommand = outtake.shoot(toTPS(TARGET_RPM));
            Scheduler.schedule(shootCommand);
        } else if (!bumper && prevBumper) {
            Scheduler.cancel(shootCommand);
            outtake.stop();
        }
        prevBumper = bumper;
        Scheduler.execute();
        currentTPS = outtake.ballMotor.getVelocity();
        telemetry.addData("motor powerr", outtake.ballMotor.getPower());
        telemetry.addData("Target RPM", TARGET_RPM);
        telemetry.addData("Current RPM", toRPM(currentTPS));
        telemetry.addData("Support RPM", toRPM(outtake.ballMotorSupport.getVelocity()));
        telemetry.addData("Gate open", outtake.gateOpen);
        telemetry.addData("Current kP", Outtake.kP);
        telemetry.addData("Current kF", Outtake.kF);
        telemetry.update();
    }
}
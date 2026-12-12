package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.PID;
@Config
@TeleOp(name = "Outtake Test", group = "testing")
public class OuttakeTest extends OpMode {
    private Outtake outtake;
    private ElapsedTime inputTimer = new ElapsedTime();

    public static double TARGET_RPM = 1000;
    public static double kP = PID.kP;
    public double currentTPS = 467;
//    public double toTPS(double RPM){
//        return (RPM * 28) / 60;
//    }

    pid = new pidController()

    pid.setConstant(kp,ki,kd)


    public double toRPM(double TPS){
        return (TPS * 60) / 28;
    }

    @Override
    public void init() {
        this.outtake = new Outtake(this);
        inputTimer.reset();
    }

    @Override
    public void loop() {
        kP = PID.kP;
        if (inputTimer.seconds() >= 0.1) {
            if (gamepad1.dpad_right) {
                TARGET_RPM += 1;
                inputTimer.reset();
            } else if (gamepad1.dpad_left) {
                TARGET_RPM -= 1;
                inputTimer.reset();
            } else if (gamepad1.dpad_up) {
                PID.kP += 0.0001;
                inputTimer.reset();
            } else if (gamepad1.dpad_down) {
                PID.kP -= 0.0001;
                inputTimer.reset();
            }
        }
        if (gamepad1.right_bumper) {
            outtake.start(toTPS(TARGET_RPM));
            currentTPS = outtake.ballMotor.getVelocity();
            telemetry.addData("Target RPM", TARGET_RPM);
            telemetry.addData("Current RPM", toRPM(currentTPS));
            telemetry.update();
        }
        if (gamepad1.left_bumper) {
            outtake.stop();
            telemetry.addLine("STOPPED THE OUTTAKE");
        }
        telemetry.addData("Current kP", PID.kP);
        telemetry.update();

    }
}

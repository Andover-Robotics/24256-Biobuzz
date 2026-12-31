package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.Constants;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;

@Config
@TeleOp(name = "Intake and Shooter Test", group = "testing")
public class IntakeShooterTest extends OpMode {
    private Outtake outtake;
    private Intake intake;
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    public Pose[] cellCoordinates = new Pose[]{
            p.of(85, 59, 0),
            p.of(59, 59, 0),
            p.of(85, 85, 0),
            p.of(59, 85, 0)
    };

    public static double TARGET_RPM = 3000;
    public double currentTPS = 0;
    public double toTPS(double RPM){
        return (RPM * 28) / 60;
    }
    public double toRPM(double TPS){
        return (TPS * 60) / 28;
    }
    @Override
    public void init() {
        this.follower = Constants.create(hardwareMap);
        this.outtake = new Outtake(this);
        this.intake = new Intake(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        if (gamepad1.right_trigger > 0.1) {
            outtake.outtake(toTPS(TARGET_RPM));
            telemetry.addLine("STARTED THE OUTTAKE");
        } else if (gamepad1.left_trigger > 0.1) {
            outtake.stop();
            telemetry.addLine("STOPPED THE OUTTAKE");
        }
        if (gamepad1.yWasPressed()) outtake.toggleGate();
        if (gamepad1.right_bumper){
          intake.intake();
          telemetry.addLine("STARTED THE INTAKE");
        } else if (gamepad1.left_bumper) {
          intake.stop();
          telemetry.addLine("STOPPED THE INTAKE");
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

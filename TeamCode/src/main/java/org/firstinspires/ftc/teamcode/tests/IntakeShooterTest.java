package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Turret;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.Constants;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;

@Config
@TeleOp(name = "Intake and Shooter Test", group = "testing")
public class IntakeShooterTest extends OpMode {
    private Outtake outtake;
    private Turret turret;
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
        this.turret = new Turret(this, follower);
        this.intake = new Intake(this);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        if (gamepad1.right_trigger > 0.1) {
            outtake.start(toTPS(TARGET_RPM));
            telemetry.addLine("STARTED THE OUTTAKE");
        } else if (gamepad1.left_trigger > 0.1) {
            outtake.stop();
            telemetry.addLine("STOPPED THE OUTTAKE");
        }
        if (gamepad1.left_trigger > 0.1){
          turret.rotateTo(turret.angle - 1);
          telemetry.addLine("ROTATING COUNTER CLOCKWISE");
        } else if (gamepad1.right_trigger > 0.1){
          turret.rotateTo(turret.angle + 1);
          telemetry.addLine("ROTATING CLOCKWISE");
        }
        if (gamepad2.dpad_up) {
          turret.lock(cellCoordinates[0]);
          telemetry.addLine("LOCKED ON CELL 0");
        } else if (gamepad2.dpad_down) {
          turret.lock(cellCoordinates[1]);
          telemetry.addLine("LOCKED ON CELL 1");
        } else if (gamepad2.dpad_right) {
          turret.lock(cellCoordinates[2]);
          telemetry.addLine("LOCKED ON CELL 2");
        } else if (gamepad2.dpad_left) {
          turret.lock(cellCoordinates[3]);
          telemetry.addLine("LOCKED ON CELL 3");
        }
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

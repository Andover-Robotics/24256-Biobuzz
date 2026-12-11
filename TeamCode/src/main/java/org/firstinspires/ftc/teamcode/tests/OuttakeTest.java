package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.PID;

@TeleOp(name = "Outtake Test", group = "testing")
public class OuttakeTest extends OpMode {
    private Outtake outtake;
    private ElapsedTime inputTimer = new ElapsedTime();

    public double TARGET_RPM = 1850;
    public double currentRPM = 1850;

    @Override
    public void init() {
        this.outtake = new Outtake(this);
        inputTimer.reset();
    }

    @Override
    public void loop() {
        if (inputTimer.seconds() >= 0.1) {
            if (gamepad1.right_trigger >0.5) {
                TARGET_RPM += 50;
                inputTimer.reset();
            } else if (gamepad1.left_trigger > 0.5) {
                TARGET_RPM -= 50;
                inputTimer.reset();
            } else if (gamepad1.dpad_up) {
                PID.kP += 0.01;
                inputTimer.reset();
            } else if (gamepad1.dpad_down) {
                PID.kP -= 0.01;
                inputTimer.reset();
            }
        }
        if (gamepad1.right_bumper) {
            outtake.start(TARGET_RPM);
            currentRPM = outtake.ballMotor.getVelocity();
            telemetry.addData("Target RPM", TARGET_RPM);
            telemetry.addData("Current RPM", currentRPM);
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

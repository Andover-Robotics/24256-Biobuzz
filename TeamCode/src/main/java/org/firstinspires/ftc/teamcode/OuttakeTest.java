package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Outtake;


@TeleOp (name = "Shooter Two Tester", group = "testing")
public class OuttakeTest extends OpMode {
    private Outtake outtake;
    public double outtakeSpeed = 1800;

    @Override
    public void init() {
        this.outtake = new Outtake(this);
    }

    @Override
    public void loop() {
        if (gamepad1.left_bumper){
            outtake.start(outtakeSpeed);
        }
        if (gamepad1.right_bumper){
            outtake.stop();
        }
    }
}
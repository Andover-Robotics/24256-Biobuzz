package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;

@TeleOp (name = "Drivetrain Test", group = "testing")
public class DrivetrainTest extends OpMode {
    private Drivetrain drivetrain;

    @Override
    public void init() {
        this.drivetrain = new Drivetrain(this);
    }

    @Override
    public void loop() {
        robot.drivetrain.moveRobot(-gamepad2.left_stick_y, gamepad2.left_stick_x, gamepad2.right_stick_x);
    }
}

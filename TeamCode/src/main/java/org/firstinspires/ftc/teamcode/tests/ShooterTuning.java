package org.firstinspires.ftc.teamcode.tests;
import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.Robot;

@Config
@TeleOp(name = "Shooter Tuning", group = "testing")
public class ShooterTuning extends OpMode {
    public static double speed = 1600; // JUS A PLACEHOLDER
    private Robot robot;

    @Override
    public void init() {
        robot = new Robot(this);
        robot.follower.setPose(PoseFactory.degrees().of(57.8, 7.5, 90));
    }

    @Override
    public void loop() {
        robot.follower.update();
        robot.drivetrain.moveRobot(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        Pose cell = robot.cellCoordinates[0];
        if (gamepad1.right_trigger > 0.1) {
            robot.outtake.outtake(speed);
        } else {
            robot.outtake.stop();
        }
        if (gamepad1.yWasPressed()) robot.outtake.toggleGate();
        if (gamepad1.right_bumper) {
            robot.intake.intake();
        } else {
            robot.intake.stop();
        }
        double x = cell.x() - robot.follower.pose().x();
        double y = cell.y() - robot.follower.pose().y();
        double distance = Math.sqrt(x * x + y * y);
        telemetry.addData("Distance", distance);
        telemetry.addData("Speed", speed);
        telemetry.addData("Robot X", robot.follower.pose().x());
        telemetry.addData("Robot Y", robot.follower.pose().y());
        telemetry.addData("Real speed", robot.outtake.ballMotor.getVelocity());
        telemetry.update();
    }
}
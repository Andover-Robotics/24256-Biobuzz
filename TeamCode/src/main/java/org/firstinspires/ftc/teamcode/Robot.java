package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

public class Robot {
    public final OpMode opMode;
    public static Robot instance;
    //update the latestPose when we actually know (should it be auto start point)
    public static Pose latestPose = PoseFactory.degrees().of(0, 0, 0);
    public final Follower follower;
    public final Drivetrain drivetrain;
    public final Intake intake;
    public final Outtake outtake;
    public final Turret turret;
    private final PoseFactory p = PoseFactory.degrees();
    public Pose[] cellCoordinates = new Pose[]{
            p.of(85, 59, 0),
            p.of(59, 59, 0),
            p.of(85, 85, 0),
            p.of(59, 85, 0)
    };
    //v(x) = x (distance from goal) --> rpm
    //command --> updates shooter speed and turret angle based on current position snd updates follower


    public Robot(OpMode opMode) {
        this.opMode = opMode;
        instance = this;
        follower = Constants.create(opMode.hardwareMap);
        drivetrain = new Drivetrain(opMode);
        intake = new Intake(opMode);
        outtake = new Outtake(opMode, 2800);
        turret = new Turret(opMode, follower);
    }
    public void update() {
        follower.update();
        outtake.update();
        turret.update();
        latestPose = follower.pose();
    }
    public Command shoot(double speed, double ms) {
        return sequential(
                instant(() -> outtake.start(speed)),
                waitMs(ms),
                instant(() -> outtake.stop())
        );
    }
}
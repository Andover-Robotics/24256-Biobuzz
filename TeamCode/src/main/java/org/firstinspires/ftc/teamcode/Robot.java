package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

public class Robot {
    public final OpMode opMode;
    public static Robot instance;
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

    public Robot(OpMode opMode) {
        this.opMode = opMode;
        instance = this;

        follower = Constants.create(opMode.hardwareMap);
        drivetrain = new Drivetrain(opMode);
        intake = new Intake(opMode);
        outtake = new Outtake(opMode);
        turret = new Turret(opMode, follower);
    }
}

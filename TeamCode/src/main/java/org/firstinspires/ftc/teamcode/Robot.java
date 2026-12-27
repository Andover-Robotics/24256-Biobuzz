package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;
import org.firstinspires.ftc.teamcode.subsystems.Turret;

public class Robot {
    public final OpMode opMode;
    public static Robot instance;
    public static Pose lastPose = PoseFactory.degrees().of(0, 0, 0);
    public final Follower follower;
    public final Drivetrain drivetrain;
    public final Intake intake;
    public final Outtake outtake;
    public final Turret turret;
    // PLACEHOLDERS: measure these on the robot
    private final double MIN_DIST = 24;   // closest spot we shoot from

    private final double MAX_DIST = 100;  // farthest spot we shoot from (inches)
    private final double MIN_TPS = 1400;  // speed that scores from MIN_DIST
    private final double MAX_TPS = 2800;  // speed that scores from MAX_DIST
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
        outtake = new Outtake(opMode);
        turret = new Turret(opMode, follower);
    }

    public double findShooterVelocity(Pose target){
        Pose current = follower.pose();
        double distance = Math.sqrt(Math.pow(target.x() - current.x(), 2) + Math.pow(target.y() - current.y(), 2));
        double t = (distance - MIN_DIST) / (MAX_DIST - MIN_DIST); // 0 = closest, 1 = farthest
        t = Math.max(0, Math.min(1, t));
        return MIN_TPS + t * (MAX_TPS - MIN_TPS);
    }

    //TODO: Create a periodic method updating everything
    //TODO: Create a timed shooting command that can be reused
    //TODO: (cont) more robust than doing it based on outtake start/stop

}
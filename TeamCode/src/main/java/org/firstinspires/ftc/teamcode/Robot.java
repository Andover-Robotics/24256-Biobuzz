package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import com.seattlesolvers.solverslib.util.InterpLUT;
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
    // {distance in inches, shooter speed that scores from there}
    // PLACEHOLDERS: add the lines from Shooter Tuning here, smallest distance first
    private final InterpLUT shooterTable = new InterpLUT()
            .add(24, 1400)
            .add(100, 2800)
            .createLUT();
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
        return shooterTable.get(distance); // fills in the speeds between the distances in the table
    }

    //TODO: Create a periodic method updating everything
    //TODO: Create a timed shooting command that can be reused
    //TODO: (cont) more robust than doing it based on outtake start/stop

}
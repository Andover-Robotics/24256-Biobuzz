package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import com.seattlesolvers.solverslib.util.InterpLUT;
import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Outtake;

public class Robot {
    public final OpMode opMode;
    public static Robot instance;
    public static Pose lastPose = PoseFactory.degrees().of(0, 0, 0);
    public final Follower follower;
    public final Drivetrain drivetrain;
    public final Intake intake;
    public final Outtake outtake;
    public final FlowerIntake flowerIntake;
    // TENTATIVE WE NEED MORE
    private final InterpLUT shooterTable = new InterpLUT()
            .add(32.04, 1400)
            .add(35.2, 1425)
            .add(42.7, 1455)
            .add(46.69, 1456)
            .add(48.01, 1465)
            .add(55.17, 1560)
            .add(64.74, 1610)

            .createLUT();
    private final PoseFactory p = PoseFactory.degrees();
    public Pose[] cellCoordinates = new Pose[]{
            p.of(59.25, 56.25, 0), // red near
            p.of(59.25, 87.75, 0), // red far
            p.of(84.75, 87.75, 0), // blue far
            p.of(84.75, 56.25, 0)  // blue near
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
        flowerIntake = new FlowerIntake(opMode);
    }

    public double findShooterVelocity(Pose target){
        Pose current = follower.pose();
        double distance = Math.sqrt(Math.pow(target.x() - current.x(), 2) + Math.pow(target.y() - current.y(), 2));
        return shooterTable.get(distance);
    }
    public int cellForArea(){
        Pose current = follower.pose();
        boolean near = current.y() < 72;
        if (current.x() < 72) {
            return near ? 0 : 1;
        }
        return near ? 3 : 2;
    }

    public void aim(Pose target){
        Pose current = follower.pose();
        double targetAngle = Math.toDegrees(Math.atan2(
                target.y() - current.y(),
                target.x() - current.x()
        ));
        follower.hold(p.of(current.x(), current.y(), targetAngle + 180));
    }

    //TODO: Create a periodic method updating everything
    //TODO: Create a timed shooting command that can be reused
    //TODO: (cont) more robust than doing it based on outtake start/stop

}
package org.firstinspires.ftc.teamcode;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.api.Paths;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Park Auto", group = "AutoMode")
public class parkauto extends OpMode {
    private Follower follower;
    private Robot robot;
    protected PoseFactory makeFactory() { return PoseFactory.degrees(); }
    protected double startX() { return 59; }
    private final PoseFactory poseFactory = makeFactory();
    private final Pose start = poseFactory.of(startX(), 10.8, 270);
    private final Pose path1Control1 = poseFactory.of(36, 20, 0);
    private final Pose path1 = poseFactory.of(12, 95, 180);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(this);
        follower = robot.follower;
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        schedule(follow(follower, path1()));
    }

    @Override
    public void loop() {
        follower.update();
        Robot.lastPose = follower.pose();
        Scheduler.execute();
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.update();
    }
}
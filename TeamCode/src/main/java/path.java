
package org.firstinspires.ftc.teamcode.pedro.auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.pedro.paths.BasicRed;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Basic Red")
public class BasicRedAuto extends OpMode {

    private Follower follower;
    private BasicRed paths;

    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        paths = new BasicRed();

        follower.setPose(paths.getStartPose());
        follower.update();

        telemetry.addLine("Basic Red Initialized");
        telemetry.update();
    }

    private Command autoRoutine() {
        return sequential(
                follow(follower, paths.path1()),
                follow(follower, paths.path2()),
                follow(follower, paths.path3()),
                follow(follower, paths.path4()),
                follow(follower, paths.path5()),
                follow(follower, paths.path6()),

        );
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData(
                "Heading",
                Math.toDegrees(follower.pose().heading())
        );
        telemetry.addData("Follower Mode", follower.mode());

        telemetry.update();
    }

    @Override
    public void stop() {
        Scheduler.reset();
    }
}

import static com.pedropathing.api.Paths.*;
        import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59, 12, 0);
    private final Pose path1 = poseFactory.of(59, 25, 90);
    private final Pose path2Start = poseFactory.of(59, 25, 90);
    private final Pose path2 = poseFactory.of(11, 12, 270);
    private final Pose path2Control1 = poseFactory.of(38.0127, 37.6866, 0);
    private final Pose path3Start = poseFactory.of(11, 12, 270);
    private final Pose path3 = poseFactory.of(59, 119, 270);
    private final Pose path3Control1 = poseFactory.of(18.7971, 115.1623, 0);
    private final Pose path4Start = poseFactory.of(59, 119, 270);
    private final Pose path4 = poseFactory.of(47, 130, 90);
    private final Pose path5 = poseFactory.of(59, 119, 90);
    private final Pose path6Start = poseFactory.of(59, 119, 90);
    private final Pose path6 = poseFactory.of(9.5948, 107.4177, 180);
    private final Pose path6Control1 = poseFactory.of(31.0358, 99.9829, 0);

    public Path path1() {
        return Paths.line(start, path1).tangent();
    }

    public Path path2() {
        return Paths.curve(path2Start, path2Control1, path2).linear(path2Start, path2);
    }

    public Path path3() {
        return Paths.curve(path3Start, path3Control1, path3).linear(path3Start, path3);
    }

    public Path path4() {
        return Paths.line(path4Start, path4).linear(path4Start, path4);
    }

    public Path path5() {
        return Paths.line(path4, path5).constant(path5);
    }

    public Path path6() {
        return Paths.curve(path6Start, path6Control1, path6).linear(path6Start, path6);
    }
}




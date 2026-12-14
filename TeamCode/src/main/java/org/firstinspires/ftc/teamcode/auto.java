package org.firstinspires.ftc.teamcode;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.api.Paths;
import org.firstinspires.ftc.teamcode.ErrorDetection;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

@Autonomous(name = "Auto", group = "AutoMode")
public class auto extends OpMode {
    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    private Robot robot;
    private final ErrorDetection errorDetector;
    private float outtakeDelay = 2000;
    private float intakeDelay = 500;
    private final double intakePowerIn = 1.0;
    private final double shooterSpeed = 2800;
    private final int lockCell = 0;

    // Poses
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

    // Path methods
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

    private Command autoRoutine() {
        //TODO: use instants calling update methods to set target rpm, aim turret, etc
        return sequential(
                follow(follower, path1()),
                //infinite(() -> robot.outtake.start(shooterSpeed)).raceWith(waitMs(outtakeDelay)),
                instant(() -> robot.outtake.stop()),
                instant(() -> robot.intake.intake(intakePowerIn)),
                follow(follower, path2()),
                waitMs(intakeDelay),
                instant(() -> robot.intake.stop()),
                follow(follower, path3()),
                infinite(() -> robot.outtake.start(shooterSpeed)).raceWith(waitMs(outtakeDelay)),
                instant(() -> robot.outtake.stop()),
                instant(() -> robot.intake.intake(intakePowerIn)),
                follow(follower, path4()),
                waitMs(intakeDelay),
                instant(() -> robot.intake.stop()),
                follow(follower, path5()),
                infinite(() -> robot.outtake.start(shooterSpeed)).raceWith(waitMs(outtakeDelay)),
                instant(() -> robot.outtake.stop()),
                follow(follower, path6())
        );
    }


    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(this);
        follower = robot.follower;
        follower.setPose(start);
        follower.update();
        errorDetector = new ErrorDetection(robot);
    }

    @Override
    public void start() {
        //TODO scheduling an infinite periodic in tandem
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        robot.turret.lock(robot.cellCoordinates[lockCell]);
        Robot.lastPose = follower.pose();
        Scheduler.execute();
        errorDetector.check(0.0125);
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Error", errorDetector.fault);
        telemetry.update();
    }
}

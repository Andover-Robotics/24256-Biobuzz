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
public class automode extends OpMode {
    private Follower follower;
    protected PoseFactory makeFactory() { return PoseFactory.degrees(); }
    protected int cell(int redCell) { return redCell; }
    protected double startX() { return 59; }
    protected double shotHeading() { return 270; }
    protected final PoseFactory poseFactory = makeFactory();
    private float spinUpDelay = 1000;
    private ErrorDetection detector;
    protected Robot robot;
    private float outtakeDelay = 2000;
    private float intakeDelay = 500;
    private float flowerDelay = 1500;
    private float driveLimit = 5000;
    private final double intakePowerIn = 1.0;
    private final int shot1Cell = 0; // red near
    private final int shot2Cell = 1; // red far

    protected final Pose start = poseFactory.of(startX(), 10.8, 270);
    protected final Pose path1 = poseFactory.of(startX(), 25, shotHeading());
    protected final Pose path2Start = poseFactory.of(startX(), 25, shotHeading());
    protected final Pose path2 = poseFactory.of(11, 12, 270);
    private final Pose path2Control1 = poseFactory.of(38.0127, 37.6866, 0);
    private final Pose path3Start = poseFactory.of(11, 12, 270);
    private final Pose path3 = poseFactory.of(59, 119, 90);
    private final Pose path3Control1 = poseFactory.of(36, 138, 0);
    private final Pose path4Start = poseFactory.of(59, 119, 90);
    private final Pose path4 = poseFactory.of(48, 130, 90);
    private final Pose path5 = poseFactory.of(59, 119, 90);
    private final Pose path6Start = poseFactory.of(59, 119, 90);
    protected final Pose path6 = poseFactory.of(12, 107.4177, 180);
    private final Pose path6Control1 = poseFactory.of(31.0358, 99.9829, 0);

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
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
        return Paths.line(path4, path5).linear(path4, path5);
    }

    public Path path6() {
        return Paths.curve(path6Start, path6Control1, path6).linear(path6Start, path6);
    }

    protected Command shoot(int cell) {
        // ts needs reviewing
        // it might be straight bs idk
        //i approve - sansar
        return sequential(
                instant(() -> robot.aim(robot.cellCoordinates[cell])),
                infinite(() -> robot.outtake.outtake(robot.findShooterVelocity(robot.cellCoordinates[cell]))).raceWith(
                  sequential(
                    waitMs(spinUpDelay),
                    instant(() -> robot.outtake.open()),
                    instant(() -> robot.intake.intake(intakePowerIn)),
                    waitMs(outtakeDelay),
                    instant(() -> {
                      robot.outtake.close();
                      robot.outtake.stop();
                    })
                  )
                ),
                instant(() -> {robot.outtake.stop();}),
                instant(() -> {robot.intake.stop();})
        );
    }

    protected Command go(Path path) {
        return follow(follower, path).raceWith(waitMs(driveLimit));
    }

    public Path parkFromShot1() {
        return Paths.curve(path1, poseFactory.of(36, 20, 0), path6).linear(path1, path6);
    }

    protected Command oneTipRoutine() {
        return sequential(
                go(path1()),
                shoot(cell(shot1Cell)),
                go(parkFromShot1())
        );
    }

    protected Command autoRoutine() {
        return sequential(
                go(path1()),
                shoot(cell(shot1Cell)),
                instant(() -> robot.intake.intake(intakePowerIn)),
                go(path2()),
                waitMs(intakeDelay),
                instant(() -> robot.intake.stop()),
                go(path3()),
                shoot(cell(shot2Cell)),
                instant(() -> robot.intake.intake(intakePowerIn)),
                instant(() -> robot.flowerIntake.open()),
                go(path4()),
                waitMs(flowerDelay),
                instant(() -> robot.flowerIntake.close()),
                instant(() -> robot.intake.stop()),
                go(path5()),
                shoot(cell(shot2Cell)),

                go(path6())
        );
    }

    @Override
    public void init() {
        Scheduler.reset();
        robot = new Robot(this);
        detector = new ErrorDetection(robot);
        follower = robot.follower;
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine()); // backup schedule(oneTipRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Robot.lastPose = follower.pose();
        Scheduler.execute();
        //detector.check(0.0125); // off nutil we check jam cheker tested on robot
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.addData("Follower Mode", follower.mode());
        telemetry.addData("Fault", detector.fault);
        telemetry.update();
    }
}

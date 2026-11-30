package org.firstinspires.ftc.teamcode.auto;

import static com.pedropathing.ivy.commands.Commands.conditional;
import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import android.graphics.ColorMatrix;

import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.groups.Groups;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems;

@Autonomous(name = "Auto", group = "Auto")
public class Auto extends OpMode {
    public PoseFactory poseFactory = PoseFactory.degrees();

    public enum ShootingSide {
        START,
        OPPOSITE
    }

    public ShootingSide previousShootingSide = ShootingSide.START;
    public ShootingSide shootingSide = ShootingSide.START;
    private boolean tipSeen;

    @Override
    public void init() {
        rorobot.intake.stop();
        
    }

    public Pose getStartingPose() {
        return poseFactory.of();
    }

    public Command getPathFromStartToStartSide() {
        return follow(
                robot.follower,
                Paths.line(
                        getStartingPose(),
                        poseFactory.of()
                ).heading(
                        Interpolator.constant(Math.toRadians())
                )
        );
    }

    public Command getGardenPath() {
        return follow(
                robot.follower,
                Paths.through(
                        poseFactory.of(),
                        poseFactory.of(),
                        poseFactory.of()
                ).heading(
                        Interpolator.piecewise()
                                .until(, Interpolator.constant(Math.toRadians()))
                                .until(, Interpolator.constant(Math.toRadians()))
                                .until(, Interpolator.constant(Math.toRadians()))
                ).with(Constants.foresightConfig.maxPathSpeed.at())
        );
    }

    public Command getPathFromGardenToOppositeSide() {
        return follow(
                robot.follower,
                Paths.through(
                        poseFactory.of(),
                        poseFactory.of(),
                        poseFactory.of()
                ).heading(
                        Interpolator.constant(Math.toRadians())
                )
        );
    }

    public Command getPathFromOppositeSideToFlower() {
        return follow(
                robot.follower,
                Paths.line(
                        poseFactory.of(),
                        poseFactory.of()
                ).heading(
                        Interpolator.constant(Math.toRadians())
                )
        );
    }


    public Command getPathFromFlowerToOppositeSide() {
        return follow(
                robot.follower,
                Paths.line(
                        poseFactory.of(),
                        poseFactory.of()
                ).heading(
                        Interpolator.constant(Math.toRadians())
                )
        );
    }

    public Command autoCommand() {
        return sequential(
                instant(robot.shooter::enable),
                getPathFromStartToStartSide(),
                robot.shooter.shootPollen(4),
                instant(robot.intake::intake),
                Groups.race(getGardenPath(), waitMs(2500)),
                waitMs(500),
                getPathFromGardenToOppositeSide(),
                robot.shooter.shootPollen(4),
                instant(robot.intake::downWxyz),
                instant(robot.intake::intake),
                getPathFromOppositeSideToFlower(),
                getPathFromFlowerToOppositeSide(),
                instant(robot.intake::upWxyz),
                robot.shooter.shootPollen(4)
        );
    }

    @Override
    public void start() {
        robot.follower.setPose(getStartingPose());
        Scheduler.schedule(autoCommand());
    }

    @Override
    public void loop() {
        
    }

    @Override
    public void stop() {
    }
}
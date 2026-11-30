package org.firstinspires.ftc.teamcode;


import com.pedropathing.follow.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com. qualcomm.robotcore.eventloop.opmode. Autonomous;
import com. pedropathing.java.util.Timer;

import java.util.Timer;

import dalvik.system.PathClassLoader;


@Autonomous(name = "Auto")

public class Autonomous extends OpMode {

    private Follower follower;
    private Timer pathTimer.opModeTimer;
    @Override

    public enum PathState {
        // emum = enumerate
        // Group of constants that take in only one set of values
        // START POSITION_END POSITION
        // DRIVE - MOVEMENT STATE
        // AIM -ATTEMPT TO AIM THE BALL
        // SHOOT - ATTEMPT TO SCORE THE BALL
    }

    PathState pathState;

    private final Pose startPose = new Pose(x: y: Math.toRadians());
                                           // wait for the others to give coordinates of the position
    private final Pose intakePose = new Pose(x: y: Math.toRadians());
    private final Pose shootPose = new Pose(x: y: Math.toRadians());

    private final Pose endPose = new Pose(x: y: Math.toRadians());

    private PathChain driveStartPosIntakePotShootPos;

    public void buildPath() {
        driveStartPosIntakePotShootPos = follower.pathBuilder()
                .addPath(new BezierLine(startPose, intakePose, shootPose))
                .setLinearHeadingInterpolation(startPose.getHeading(). shootPose.getheading())
                .build()
        driveShootPosEndPos = follower.pathBuilder()
                .addPath(new BezierLline(shootPose, endPose))
                .setLinearHeadingInterpolation(shootPose.getHeading(). endPose.getHeading())
                .build();

    }
    public void statePathUpdate() {
        switch(pathState) {
            case DRIVE_STARTPOS_SHOOT_POS:
                follower.followpath(driveStartPosIntakePotShootPos, "holdEnd" true);
                setPathState(PathState.SHOOT_PRELOAD); // reset the timer & make new state
                break;
            case SHOOT_PRELOAD:
                //TODO added logic to flywheel motors
                //check if follower done it's path?
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 5){
                    follower.followPath(driveStartPosIntakePotShootPos,"holdEnd" true);
                    setPathState(PathState.DRIVE_SHOOTPOS_ENDPOS);
                }

            }
            break;
        case DRIVE_SHOOTPOS_ENDPOS:
            //All done!
            if (ffollower.isBusy)()){
                telemetry.addLine("Done all Paths");
        }
        default:
            telemetry.addLine("No State Command");
    }

    public void setPathState(PathState newState) {
        pathState = newState
        pathTimer.resetTimer();
    }

    @Override
    public void init() {
                //initialize
        pathState = PathState.DRIVE_STARTPOS_INTAKE_POS_SHOOT_POS
        pathTimer  = new Timer();
        opModeTimer = new TImer();
        opModeTimer.resetTimer();
        follower = Constants.createFollower(hardwareMap);

        buildPaths();
        follower.setPose(startPose);
    }


    public void start() {
        opModeTimer.resetTimer();
        setPathState(pathState);
    }
    @Override
    public void loop() {
        follower.update();
        statePathUpdate();

        telemetry.addDate(caption "path state", pathstate.toString());
        telemetry.addDate(caption "x", follower.getPose().getX());
        telemetry.addDate(caption "y", follower.getPose().getY());
        telemetry.addDate(caption "heading", follower.getPose().getHeading());
        telemetry.addDate(caption "Path time", pathTimer.getElapsedTimerSeconds());

    }

}



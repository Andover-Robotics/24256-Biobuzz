package org.firstinspires.ftc.teamcode;
import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Command;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

// second starting spot if our partner wants ours
@Config
@Autonomous(name = "Auto B", group = "AutoMode")
public class AutoB extends automode {
    public static double partnerWait = 0; // ms

    @Override protected double startX() { return 36; }
    @Override protected double shotHeading() { return 233.35; } // faces red near

    @Override
    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    @Override
    public Path path2() {
        return Paths.curve(path2Start, poseFactory.of(11, 32, 0), path2).linear(path2Start, path2);
    }

    @Override
    public Path parkFromShot1() {
        return Paths.line(path1, path6).linear(path1, path6);
    }

    @Override
    protected Command autoRoutine() {
        return sequential(waitMs(partnerWait), super.autoRoutine());
    }

}

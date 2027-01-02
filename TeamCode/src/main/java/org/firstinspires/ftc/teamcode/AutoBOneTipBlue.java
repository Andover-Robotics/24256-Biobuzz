package org.firstinspires.ftc.teamcode;
import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Auto B One Tip Blue", group = "AutoMode")
public class AutoBOneTipBlue extends AutoBOneTip {
    @Override protected PoseFactory makeFactory() { return PoseFactory.degrees().mirrorAroundPoint(72, 72); }
    @Override protected int cell(int redCell) { return redCell + 2; }
}

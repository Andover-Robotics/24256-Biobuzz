package org.firstinspires.ftc.teamcode;
import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Park Auto B Blue", group = "AutoMode")
public class ParkAutoBBlue extends ParkAutoB {
    @Override protected PoseFactory makeFactory() { return PoseFactory.degrees().mirrorAroundPoint(72, 72); }
}

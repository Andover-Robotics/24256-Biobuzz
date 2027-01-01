package org.firstinspires.ftc.teamcode;
import com.pedropathing.api.PoseFactory;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous(name = "Park Auto Blue", group = "AutoMode")
public class parkautoblue extends parkauto {
    @Override protected PoseFactory makeFactory() { return PoseFactory.degrees().mirrorAroundPoint(72, 72); }
}
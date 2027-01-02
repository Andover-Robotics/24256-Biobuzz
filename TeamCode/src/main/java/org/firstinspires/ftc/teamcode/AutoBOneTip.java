package org.firstinspires.ftc.teamcode;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

@Autonomous(name = "Auto B One Tip", group = "AutoMode")
public class AutoBOneTip extends AutoB {
    @Override
    protected Command autoRoutine() {
        return sequential(waitMs(partnerWait), oneTipRoutine());
    }
}

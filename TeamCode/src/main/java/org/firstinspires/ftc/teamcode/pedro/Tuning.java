package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

public class Tuning {
    @Tuner(name = "1 Mecanum")
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

    @Tuner(name = "2 Pinpoint")
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    @Tuner(name = "3 Foresight")
    public static Procedure foresightTuner() {
        return new ForesightTuner(h -> new PinpointLocalizer(h, Constants.localizerConfig), h -> new Mecanum(h, Constants.drivetrainConfig));
    }

    @Tuner(name = "4 Tests")
    public static Procedure tests() {
        return new Tests(h -> new Mecanum(h, Constants.drivetrainConfig), h -> new PinpointLocalizer(h, Constants.localizerConfig), () -> new Foresight(Constants.foresightConfig));
    }

}
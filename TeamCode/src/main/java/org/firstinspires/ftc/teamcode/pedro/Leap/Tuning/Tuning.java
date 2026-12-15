package org.firstinspires.ftc.teamcode.pedro.Leap.Tuning;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.revhub.localizers.TwoWheelLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;

import org.firstinspires.ftc.teamcode.pedro.Frog.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.Frog.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.Frog.procedures.Tests;
import org.firstinspires.ftc.teamcode.pedro.Frog.procedures.ThreeWheelIMUTuner;
import org.firstinspires.ftc.teamcode.pedro.Frog.procedures.TwoWheelTuner;

public class Tuning {
    @Tuner
    public static Procedure mecanumTuner() {return new MecanumTuner();}

    @Tuner
    public static Procedure twoWheelTuner() {return new TwoWheelTuner();}

    @Tuner
    public static Procedure threeWheelIMUTuner() {return new ThreeWheelIMUTuner();}

    @Tuner
    public static Procedure foresightTuner() {
        return new ForesightTuner((hardwareMap) -> new TwoWheelLocalizer(hardwareMap, Constants.localizerConfig), (hardwareMap) -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
    }

//    @Tuner
//    public static Procedure tests() {
//        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, Constants.localizerConfig)), () -> new Foresight(Constants.foresightConfig));
//    }
}

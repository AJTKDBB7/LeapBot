package org.firstinspires.ftc.teamcode.pedro.Leap.BasicDrive;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Basic")
public class BasicDriving extends OpMode {
    DriveTypes driveTypes = new DriveTypes();
    double forward, strafe, rotate, intake;
    boolean drive;

    @Override
    public void init() {
        driveTypes.init(hardwareMap);
    }

    @Override
    public void loop() {
        forward = gamepad2.left_stick_y;
        strafe = gamepad2.left_stick_x;
        rotate = gamepad2.right_stick_x;
        intake = gamepad2.right_trigger;

        if (gamepad2.dpad_up) {
            drive = !drive;
        }

        if (intake > .1) {
            driveTypes.intakeMotor.setPower(0.5);
        }
        else if (intake <= .1) {
            driveTypes.intakeMotor.setPower(0);
        }

        if (drive) {
        driveTypes.robotDrive(forward, strafe, rotate);
        }
        else if (!drive) {
            driveTypes.fieldDrive(forward, strafe, rotate);
        }

        telemetry();
    }

    public void telemetry() {
        telemetry.addData("forward", gamepad1.left_stick_y);
        telemetry.addData("strafe", gamepad1.left_stick_x);
        telemetry.addData("rotate", gamepad1.right_stick_x);

        telemetry.addLine("");

        if (drive) {
            telemetry.addLine("Robot Drive");
        }
        else if (!drive) {
            telemetry.addLine("Field Drive");
        }
        telemetry.update();
    }
}

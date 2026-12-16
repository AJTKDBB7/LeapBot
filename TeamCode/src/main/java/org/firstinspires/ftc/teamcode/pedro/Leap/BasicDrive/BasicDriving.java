package org.firstinspires.ftc.teamcode.pedro.Leap.BasicDrive;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Basic")
public class BasicDriving extends OpMode {
    DriveTypes driveTypes = new DriveTypes();
    double forward, strafe, rotate;
    boolean drive;

    @Override
    public void init() {
        driveTypes.init(hardwareMap);
    }

    @Override
    public void loop() {
        forward = gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (gamepad1.dpad_up) {
            drive = !drive;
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

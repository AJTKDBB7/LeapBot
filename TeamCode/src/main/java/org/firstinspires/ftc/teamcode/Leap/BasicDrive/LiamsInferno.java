package org.firstinspires.ftc.teamcode.Leap.BasicDrive;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Liam's Inferno")
public class LiamsInferno extends OpMode {
    DriveTypes driveTypes = new DriveTypes();
    double forward, strafe, rotate, intake;
    boolean drive = true;

    @Override
    public void init() {
        driveTypes.init(hardwareMap);
    }

    @Override
    public void loop() {

        double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
        double x = gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
        double rx = gamepad1.right_stick_x;

        // Denominator is the largest motor power (absolute value) or 1
        // This ensures all the powers maintain the same ratio,
        // but only if at least one is out of the range [-1, 1]
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        driveTypes.intakeMotor.setPower(-gamepad1.right_trigger * 0.2);

        driveTypes.frontLeftMotor.setPower(frontLeftPower);
        driveTypes.backLeftMotor.setPower(backLeftPower);
        driveTypes.frontRightMotor.setPower(frontRightPower);
        driveTypes.backRightMotor.setPower(backRightPower);


//        forward = gamepad2.left_stick_y;
//        strafe = gamepad2.left_stick_x;
//        rotate = gamepad2.right_stick_x;
//        intake = gamepad2.right_trigger;
//
//        if (gamepad2.dpad_up) {
//            drive = !drive;
//        }
//
//        if (intake > .1) {
//            driveTypes.intakeMotor.setPower(0.5);
//        }
//        else if (intake <= .1) {
//            driveTypes.intakeMotor.setPower(0);
//        }
//
//        if (drive) {
//        driveTypes.robotDrive(forward, strafe, rotate);
//        }
//        else if (!drive) {
//            driveTypes.fieldDrive(forward, strafe, rotate);
//        }

        telemetry.addData("forward", gamepad1.left_stick_y);
        telemetry.addData("strafe", gamepad1.left_stick_x);
        telemetry.addData("rotate", gamepad1.right_stick_x);

//        telemetry.addLine("");
//
//        if (drive) {
//            telemetry.addLine("Robot Drive");
//        }
//        else if (!drive) {
//            telemetry.addLine("Field Drive");
//        }
        telemetry.update();
    }
}

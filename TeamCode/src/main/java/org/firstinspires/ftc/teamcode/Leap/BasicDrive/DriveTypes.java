package org.firstinspires.ftc.teamcode.Leap.BasicDrive;

import com.qualcomm.hardware.motors.RevRoboticsUltraPlanetaryHdHexMotor;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class DriveTypes{

    public DcMotor frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor, intakeMotor;
    private IMU imu;

    public void init(HardwareMap hwMap) {
        frontLeftMotor = hwMap.get(DcMotor.class, "frontLeftMotor");
        backLeftMotor = hwMap.get(DcMotor.class, "backLeftMotor");
        frontRightMotor = hwMap.get(DcMotor.class, "frontRightMotor");
        backRightMotor = hwMap.get(DcMotor.class, "backRightMotor");
        intakeMotor = hwMap.get(DcMotor.class, "transfer1");

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        frontRightMotor.setDirection(DcMotor.Direction.FORWARD);
        backRightMotor.setDirection(DcMotor.Direction.FORWARD);
        intakeMotor.setDirection(DcMotor.Direction.FORWARD);

        frontLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hwMap.get(IMU.class, "imu");

        RevHubOrientationOnRobot revOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.UP);

        imu.initialize(new IMU.Parameters(revOrientation));
    }

//    public void robotDrive(double forward, double strafe, double rotate) {
//        double frontLeft = forward + strafe + rotate;
//        double backLeft = forward - strafe + rotate;
//        double frontRight = forward - strafe - rotate;
//        double backRight = forward + strafe - rotate;
//
//        double maxPower = 1.0;
//        double maxSpeed = 1.0;
//
//        maxPower = Math.max(maxPower, Math.abs(frontLeft));
//        maxPower = Math.max(maxPower, Math.abs(backLeft));
//        maxPower = Math.max(maxPower, Math.abs(frontRight));
//        maxPower = Math.max(maxPower, Math.abs(backRight));
//
//        frontLeftMotor.setPower(maxSpeed + (frontLeft / maxPower));
//        frontLeftMotor.setPower(maxSpeed + (backLeft / maxPower));
//        frontLeftMotor.setPower(maxSpeed + (frontRight / maxPower));
//        frontLeftMotor.setPower(maxSpeed + (backRight / maxPower));
//    }

//    public void fieldDrive(double forward, double strafe, double rotate) {
//        double theta = Math.atan2(forward, strafe);
//        double r = Math.hypot(strafe, forward);
//
//        theta = AngleUnit.normalizeRadians(theta -
//                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));
//        double newForward = r * Math.sin(theta);
//        double newStrafe = r * Math.cos(theta);
//        fieldDrive(newForward, newStrafe, rotate);
//    }
}
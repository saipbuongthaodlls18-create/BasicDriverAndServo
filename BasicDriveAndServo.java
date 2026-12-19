package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp(name = "Dieu Khien Co Ban", group = "Linear OpMode")
public class BasicDriveAndServo extends LinearOpMode {

    private DcMotor leftMotor;
    private DcMotor rightMotor;
    private Servo myServo;

    @Override
    public void runOpMode() {
        leftMotor = hardwareMap.get(DcMotor.class, "leftMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "rightMotor");
        myServo = hardwareMap.get(Servo.class, "myServo");
        leftMotor.setDirection(DcMotor.Direction.REVERSE);
        rightMotor.setDirection(DcMotor.Direction.FORWARD);
        myServo.setPosition(0.0);
        telemetry.addData("Status", "Da san sang");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()){
            double leftPower = -gamepad1.left_stick_y;
            double rightPower = -gamepad1.right_stick_y;

            leftMotor.setPower(leftPower);
            rightMotor.setPower(rightPower);
            if (gamepad1.a) {
                myServo.setPosition(1.0);
            } else if (gamepad1.b) {
                myServo.setPosition(0.0);
            }

            telemetry.addData("Left Power", "%.2f", leftPower);
            telemetry.addData("Right Power", "%.2f", rightPower);
            telemetry.addData("Servo Position", "%.2f", myServo.getPosition());
            telemetry.update();
        }
    }
}

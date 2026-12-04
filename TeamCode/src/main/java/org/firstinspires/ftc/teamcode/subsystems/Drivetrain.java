package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
public class Drivetrain {
    public final DcMotorEx frontLeftMotor;
    public final DcMotorEx backLeftMotor;
    public final DcMotorEx frontRightMotor;
    public final DcMotorEx backRightMotor;
    private final OpMode opMode;
    public Drivetrain(OpMode opMode){

        this.opMode = opMode;
        frontLeftMotor = opMode.hardwareMap.get(DcMotorEx.class, "lf");
        backLeftMotor = opMode.hardwareMap.get(DcMotorEx.class, "lr");
        frontRightMotor = opMode.hardwareMap.get(DcMotorEx.class, "rf");
        backRightMotor = opMode.hardwareMap.get(DcMotorEx.class, "rr");

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void moveRobot(double lsy, double lsx, double rsx) {
        double y = lsy;
        double x = lsx;
        double rx = rsx;

        double denominator = Math.max(Math.abs(y) + Math.abs(x)  + Math.abs(rx), 1);
        frontLeftMotor.setPower((y + x + rx) / denominator);
        backLeftMotor.setPower((y - x + rx) / denominator);
        frontRightMotor.setPower((y - x - rx) / denominator);
        backRightMotor.setPower((y + x - rx) / denominator);
    }

    public void stop() {
        moveRobot(0, 0, 0);
    }
}

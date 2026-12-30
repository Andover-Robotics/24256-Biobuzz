package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
public class Drivetrain {
    public final DcMotor fl;
    public final DcMotor bl;
    public final DcMotor fr;
    public final DcMotor br;
    private final OpMode opMode;
    public Drivetrain(OpMode opMode){

        this.opMode = opMode;
        fl = opMode.hardwareMap.get(DcMotor.class, "frontLeftMotor");
        bl = opMode.hardwareMap.get(DcMotor.class, "backLeftMotor");
        fr = opMode.hardwareMap.get(DcMotor.class, "frontRightMotor");
        br = opMode.hardwareMap.get(DcMotor.class, "backRightMotor");

        fl.setDirection(DcMotor.Direction.REVERSE);
        bl.setDirection(DcMotor.Direction.REVERSE);
        fr.setDirection(DcMotor.Direction.FORWARD);
        br.setDirection(DcMotor.Direction.REVERSE);
        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void moveRobot(double lsy, double lsx, double rsx) {
        double y = lsy;
        double x = lsx;
        double rx = rsx;

        double denominator = Math.max(Math.abs(y) + Math.abs(x)  + Math.abs(rx), 1);
        fl.setPower((y + x + rx) / denominator);
        bl.setPower((y - x + rx) / denominator);
        fr.setPower((y - x - rx) / denominator);
        br.setPower((y + x - rx) / denominator);
    }
}

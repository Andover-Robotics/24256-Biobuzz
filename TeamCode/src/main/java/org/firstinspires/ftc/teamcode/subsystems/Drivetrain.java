package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

public class Drivetrain {
    public final DcMotor fl;
    public final DcMotor bl;
    public final DcMotor fr;
    public final DcMotor br;
    private final OpMode opMode;
    public Drivetrain(OpMode opMode){

        this.opMode = opMode;
        fl = opMode.hardwareMap.get(DcMotor.class, "fl");
        bl = opMode.hardwareMap.get(DcMotor.class, "bl");
        fr = opMode.hardwareMap.get(DcMotor.class, "fr");
        br = opMode.hardwareMap.get(DcMotor.class, "br");
        fl.setDirection(DcMotor.Direction.FORWARD);
        br.setDirection(DcMotor.Direction.FORWARD);
        fr.setDirection(DcMotor.Direction.FORWARD);
        bl.setDirection(DcMotor.Direction.FORWARD);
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

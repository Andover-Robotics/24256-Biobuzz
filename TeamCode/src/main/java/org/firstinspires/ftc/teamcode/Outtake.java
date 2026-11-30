package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
public class Outtake {
    public final OpMode opMode;
    public final DcMotorEx ballMotor;
    public final DcMotorEx ballMotorSupport;
    public final PID ballMotorController;
    public final PID supportMotorController;
    public boolean isRunning;
    public double toggleTarget;

    public Outtake(OpMode opMode, double toggleTarget){
        this.opMode = opMode;
        this.ballMotor = opMode.hardwareMap.get(DcMotorEx.class, "ballMotor");
        this.ballMotorSupport = opMode.hardwareMap.get(DcMotorEx.class, "ballMotorSupport");
        this.toggleTarget = toggleTarget;
        isRunning = false;
    }

    public void start(double target){
        isRunning = true;
        double current = ballMotor.getVelocity();
        double power = ballMotorController.pid(target, current);
        ballMotor.setPower(power);
        current = ballMotorSupport.getVelocity();
        power = supportMotorController.pid(target, current);
        ballMotorSupport.setPower(power);
    }

    public void stop(){
        isRunning = false;
        ballMotor.setPower(0);
        ballMotorSupport.setPower(0);
        ballMotorController.reset();
        supportMotorController.reset();
    }

    public void toggle(){
        if (isRunning){
            stop();
        } else{
            start(double toggleTarget);
        }
    }
}

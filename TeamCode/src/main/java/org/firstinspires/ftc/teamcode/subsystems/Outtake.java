package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
public class Outtake {
    public final OpMode opMode;
    public final DcMotorEx ballMotor;
    public final DcMotorEx ballMotorSupport;
    public final PID ballMotorController = new PID();
    public final PID supportMotorController = new PID();
    public boolean isRunning;
    public double toggleTarget;
    //public final Servo gate;
    public final double CLOSED = 1;
    public final double OPEN = 0;

    public Outtake(OpMode opMode){
        this.opMode = opMode;
        this.ballMotor = opMode.hardwareMap.get(DcMotorEx.class, "ballMotor");
        this.ballMotorSupport = opMode.hardwareMap.get(DcMotorEx.class, "ballMotorSupport");
        this.ballMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.ballMotorSupport.setDirection(DcMotorSimple.Direction.FORWARD);
        this.toggleTarget = toggleTarget;
        //this.gate = opMode.hardwareMap.get(Servo.class, "gate");
        isRunning = false;
    }

    public void start(double target){
        isRunning = true;
        //gate.setPosition(OPEN);
        double current = ballMotor.getVelocity();
        double power = ballMotorController.pid(target, current);
        ballMotor.setPower(power);
        current = ballMotorSupport.getVelocity();
        power = supportMotorController.pid(target, current);
        ballMotorSupport.setPower(power);
    }

    public void stop(){
        isRunning = false;
        //gate.setPosition(CLOSED);
        ballMotor.setPower(0);
        ballMotorSupport.setPower(0);
        ballMotorController.reset();
        supportMotorController.reset();
    }

    public void toggle(){
        if (isRunning){
            stop();
        } else{
            start(toggleTarget);
        }
    }

}

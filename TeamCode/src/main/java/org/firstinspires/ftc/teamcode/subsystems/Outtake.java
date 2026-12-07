package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
public class Outtake {
    public final OpMode opMode;
    public final DcMotorEx ballMotor;
    public final DcMotorEx ballMotorSupport;
    public final PID ballMotorController = new PID();
    public final PID supportMotorController = new PID();
    public boolean isRunning;
    public double toggleTarget;
    public final Servo gate;
    public double targetSpeed;
    public final double CLOSED = 0;
    public final double OPEN = 0.5;
    public Outtake(OpMode opMode, double toggleTarget){
        this.opMode = opMode;
        this.ballMotor = opMode.hardwareMap.get(DcMotorEx.class, "ballMotor");
        this.ballMotorSupport = opMode.hardwareMap.get(DcMotorEx.class, "ballMotorSupport");
        this.toggleTarget = toggleTarget;
        this.gate = opMode.hardwareMap.get(Servo.class, "gate");
        isRunning = false;
    }
    public void start(double target){
        targetSpeed = target;
        isRunning = true;
        gate.setPosition(OPEN);
        update();
    }
    public void stop(){
        isRunning = false;
        gate.setPosition(CLOSED);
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
    public void update(){
        if (!isRunning){
            return;
        }
        else{
            double currentMain = ballMotor.getVelocity();
            double mainPower = ballMotorController.pid(targetSpeed, currentMain);
            double currentSupport = ballMotorSupport.getVelocity();
            double supportPower = supportMotorController.pid(targetSpeed, currentSupport);
            ballMotor.setPower(mainPower);
            ballMotorSupport.setPower(supportPower);
        }
    }
    public void setTargetSpeed(double target){
        targetSpeed = target;
    }
}
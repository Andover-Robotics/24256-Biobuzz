package org.firstinspires.ftc.teamcode.subsystems;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.controller.PIDFController;

@Config
public class Outtake {
    public static double kP = 0;
    public static double kF = 1.0 / 2800.0;
    public final OpMode opMode;
    public final DcMotorEx ballMotor;
    public final DcMotorEx ballMotorSupport;
    public final PIDFController controller = new PIDFController(kP, 0, 0, kF);
    public boolean isRunning;
    public double toggleTarget = 1400; // THIS IS ON PURPOUSE THIS IS 3000RPM
    public double targetSpeed;
    public final double CLOSED = 1;
    public final double OPEN = 0;

    public Outtake(OpMode opMode){
        this.opMode = opMode;
        this.ballMotor = opMode.hardwareMap.get(DcMotorEx.class, "ballMotor");
        this.ballMotorSupport = opMode.hardwareMap.get(DcMotorEx.class, "ballMotorSupport");
        this.ballMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.ballMotorSupport.setDirection(DcMotorSimple.Direction.FORWARD);
        this.ballMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.ballMotorSupport.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        //this.gate = opMode.hardwareMap.get(Servo.class, "gate");  // for now out bcuz we dont got the gate yet
        isRunning = false;
    }
    public void start(double target){
        isRunning = true;
        targetSpeed = target;
        //gate.setPosition(OPEN);
        controller.setPIDF(kP, 0, 0, kF);
        double current = ballMotor.getVelocity();
        double power = controller.calculate(current, targetSpeed);
        power = Math.max(-1, Math.min(1, power));
        ballMotor.setPower(power);
        ballMotorSupport.setPower(power);
    }
    public void stop(){
        isRunning = false;
        //gate.setPosition(CLOSED);
        ballMotor.setPower(0);
        ballMotorSupport.setPower(0);
        controller.reset();
    }
    public void toggle(){
        if (isRunning){
            stop();
        }
        else{
            start(toggleTarget);
        }
    }
}

package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.controller.PIDFController;

@Config
public class Outtake {
    public static double kF = 1.0 / 2800.0;
    public final OpMode opMode;
    public static double kP = 0.002; // USED TO BE 0 IDK WE NEED TO TUNE
    public static double READY = 0.97; // THIS IS A PLACEHOLDER IDK WHAT SPEED WE WANT TO OPEN GATE AT

    public final DcMotorEx ballMotor;
    public final DcMotorEx ballMotorSupport;

    public final Servo gate;

    public final PIDFController controller = new PIDFController(kP, 0, 0, kF);
    public boolean isRunning;
    public boolean gateOpen = false;
    public double toggleTarget = 1400; // THIS IS ON PURPOSE THIS IS 3000RPM
    public double targetSpeed;
    public static double CLOSED = .82;
    public static double OPEN = 1;

    public Outtake(OpMode opMode){
        this.opMode = opMode;
        this.ballMotor = opMode.hardwareMap.get(DcMotorEx.class, "ballMotor");
        this.ballMotorSupport = opMode.hardwareMap.get(DcMotorEx.class, "ballMotorSupport");
        this.ballMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        this.ballMotorSupport.setDirection(DcMotorSimple.Direction.FORWARD);
        this.ballMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.ballMotorSupport.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        this.gate = opMode.hardwareMap.get(Servo.class, "gate");
        isRunning = false;
    }

    public void startShooting(double target){
        isRunning = true;
        targetSpeed = target;
        controller.setPIDF(kP, 0, 0, kF);
        double current = ballMotor.getVelocity();
        double power = controller.calculate(current, targetSpeed);
        power = Math.max(-1, Math.min(1, power));
        ballMotor.setPower(power);
        ballMotorSupport.setPower(power);
    }

    public void start(double target){
        startShooting(target);
        if (!gateOpen && target > 0 && ballMotor.getVelocity() >= READY * target){
            gate.setPosition(OPEN);
            gateOpen = true;
        }
    }

    // COMMAND RUNS START UNTIL ITS CANCELLED
    public Command shoot(double target){
        return infinite(() -> start(target));
    }

    public void stop(){
        isRunning = false;
        gateOpen = false;
        gate.setPosition(CLOSED);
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
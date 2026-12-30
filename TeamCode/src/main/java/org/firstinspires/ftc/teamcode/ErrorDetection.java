package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.api.PoseFactory;
import org.firstinspires.ftc.teamcode.Constants;
import org.firstinspires.ftc.teamcode.Robot;

// when we make the main auto thing have this inside the main loop for that and run 'check' continously
// the check() is finished, the fix() works for the intake and outtake (maybe) but idk, will need more consideration for drivetrain fixes
public class ErrorDetection {
  public enum Faults {
    NONE, MOTOR_JAM, INTAKE_JAM, OUTTAKE_JAM
  }

  public final Robot bot;
  public final double MAX_TPS = 3000; // change this if it's wrong
  public final double MAX_TIME = 0.5;
  public Faults fault = Faults.NONE;
  public double MotorJamTime = 0;
  public double IntakeJamTime = 0;
  public double OuttakeJamTime = 0;

  public ErrorDetection(Robot bot) {
    this.bot = bot;
  }

  public void check(double deltaTime) {
    double[] expectedMotorSpeed = {
            powerToTPS(bot.drivetrain.frontLeftMotor.getPower()),
            powerToTPS(bot.drivetrain.frontRightMotor.getPower()),
            powerToTPS(bot.drivetrain.backLeftMotor.getPower()),
            powerToTPS(bot.drivetrain.backRightMotor.getPower())
    };
    double[] expectedIntakeSpeed = {
            powerToTPS(bot.intake.ballMotorOne.getPower()),
            powerToTPS(bot.intake.ballMotorTwo.getPower())
    };
    double[] expectedOuttakeSpeed = {
            powerToTPS(bot.outtake.ballMotor.getPower()),
            powerToTPS(bot.outtake.ballMotorSupport.getPower())
    };
    double[] actualMotorSpeed = {
            bot.drivetrain.frontLeftMotor.getPower(),
            bot.drivetrain.frontRightMotor.getPower(),
            bot.drivetrain.backLeftMotor.getPower(),
            bot.drivetrain.backRightMotor.getPower()
    };
    double[] actualIntakeSpeed = {
            bot.intake.ballMotorOne.getVelocity(),
            bot.intake.ballMotorTwo.getVelocity()
    };
    double[] actualOuttakeSpeed = {
            bot.outtake.ballMotor.getVelocity(),
            bot.outtake.ballMotorSupport.getVelocity()
    };
    boolean jammed = false;

    if (fault != Faults.NONE) {
      fix();
      return;
    }

    for (int i = 0; i < 4; i++) {
      if (expectedMotorSpeed[i] != actualMotorSpeed[i]) {
        jammed = true;
        MotorJamTime += deltaTime;
        break;
      }
    }
    if (MotorJamTime >= MAX_TIME) {
      fault = Faults.MOTOR_JAM;
      return;
    } else if (!jammed) {
      MotorJamTime = 0;
    }
    jammed = false;

    for (int i = 0; i < 2; i++) {
      if (expectedIntakeSpeed[i] != actualIntakeSpeed[i]) {
        jammed = true;
        IntakeJamTime += deltaTime;
        break;
      }
    }

    if (IntakeJamTime >= MAX_TIME) {
      fault = Faults.INTAKE_JAM;
      return;
    } else if (!jammed) {
      IntakeJamTime = 0;
    }
    jammed = false;

    for (int i = 0; i < 2; i++) {
      if (expectedOuttakeSpeed[i] != actualOuttakeSpeed[i]) {
        jammed = true;
        OuttakeJamTime += deltaTime;
        break;
      }
    }

    if (OuttakeJamTime >= MAX_TIME) {
      fault = Faults.OUTTAKE_JAM;
      return;
    } else if (!jammed) {
      OuttakeJamTime = 0;
    }
    jammed = false;
  }

  private double powerToTPS(double power) {
    return power * MAX_TPS;
  }

  public void fix() {
    if (fault == Faults.NONE) {
      return;
    }
    if (fault == Faults.MOTOR_JAM) {
      MotorJamTime = 0;
      fault = Faults.NONE;
    }
    if (fault == Faults.INTAKE_JAM) {
      double speed = bot.intake.ballMotorOne.getPower() * 2800;
      bot.intake.stop();
      try {
        Thread.sleep(500);
        bot.intake.intake(-2800);
        Thread.sleep(2000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      bot.intake.intake(speed);
      IntakeJamTime = 0;
      fault = Faults.NONE;
    }
    if (fault == Faults.OUTTAKE_JAM) {
      double speed = bot.outtake.ballMotor.getPower() * 2800;
      bot.outtake.stop();
      try {
        Thread.sleep(500);
        bot.outtake.start(-2800);
        Thread.sleep(2000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      bot.outtake.start(speed);
      OuttakeJamTime = 0;
      fault = Faults.NONE;
    }
  }
}

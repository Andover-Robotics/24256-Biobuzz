package org.firstinspires.ftc.teamcode;
import org.firstinspires.ftc.teamcode.Robot;

public class ErrorDetection {
  public enum Faults {
    NONE, MOTOR_JAM, INTAKE_JAM, OUTTAKE_JAM
  }

  public final Robot bot;
  public final double MAX_TPS = 2800;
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
            bot.drivetrain.frontLeftMotor.getVelocity(),
            bot.drivetrain.frontRightMotor.getVelocity(),
            bot.drivetrain.backLeftMotor.getVelocity(),
            bot.drivetrain.backRightMotor.getVelocity()
    };
    double[] actualIntakeSpeed = {
            bot.intake.ballMotorOne.getVelocity(),
            bot.intake.ballMotorTwo.getVelocity()
    };
    double[] actualOuttakeSpeed = {
            bot.outtake.ballMotor.getVelocity(),
            bot.outtake.ballMotorSupport.getVelocity()
    };

    if (fault != Faults.NONE) {
      fix();
      return;
    }

    for (int i = 0; i < 4; i++) {
      if (expectedMotorSpeed[i] != actualMotorSpeed[i]) {
        MotorJamTime += deltaTime;
        break;
      }
    }
    if (MotorJamTime >= MAX_TIME) {
      fault = Faults.MOTOR_JAM;
      return;
    }

    for (int i = 0; i < 2; i++) {
      if (expectedIntakeSpeed[i] != actualIntakeSpeed[i]) {
        IntakeJamTime += deltaTime;
        break;
      }
    }
    if (IntakeJamTime >= MAX_TIME) {
      fault = Faults.INTAKE_JAM;
      return;
    }

    for (int i = 0; i < 2; i++) {
      if (expectedOuttakeSpeed[i] != actualOuttakeSpeed[i]) {
        OuttakeJamTime += deltaTime;
        break;
      }
    }
    if (OuttakeJamTime >= MAX_TIME) {
      fault = Faults.OUTTAKE_JAM;
      return;
    }
  }

  private double powerToTPS(double power) {
    return power * MAX_TPS;
  }

  public void fix() {
    if (fault == Faults.NONE) {
      return;
    }
    if (fault == Faults.MOTOR_JAM) {
      bot.drivetrain.stop();
      MotorJamTime = 0;
      fault = Faults.NONE;
    }
    if (fault == Faults.INTAKE_JAM) {
      double power = bot.intake.ballMotorOne.getPower();
      bot.intake.stop();
      try {
        Thread.sleep(500);
        bot.intake.intake(-1.0);
        Thread.sleep(2000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      bot.intake.intake(power);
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
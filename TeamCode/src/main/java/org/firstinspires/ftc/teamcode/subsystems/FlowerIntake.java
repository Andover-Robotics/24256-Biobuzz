package org.firstinspires.ftc.teamcode.subsystems;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;

@Config
public class FlowerIntake{
  public final OpMode opMode;
  public final Servo flowerServo;
  public static double OPEN = 0.4;
  public static double CLOSE = 0.6;
  public boolean isOpen;

  public FlowerIntake(OpMode opMode){
    this.opMode = opMode;
    this.flowerServo = opMode.hardwareMap.get(Servo.class, "flowerServo");
    isOpen = false;
  }

  public void open(){
    flowerServo.setPosition(OPEN);
    isOpen = true;
  }

  public void close(){
    flowerServo.setPosition(CLOSE);
    isOpen = false;
  }

  public void toggle(){
    if (!isOpen){
      open();
    } else {
      close();
    }
  }
}
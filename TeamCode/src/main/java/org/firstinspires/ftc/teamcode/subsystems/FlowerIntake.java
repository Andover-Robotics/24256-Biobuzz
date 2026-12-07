package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerIntake{
  public final OpMode opMode;
  public final Servo flowerServo1;
  public final Servo flowerServo2;
  public final double OPEN = -90;
  public double CLOSE = 90;
  public boolean isOpen;
  
  public FlowerIntake(OpMode opMode){
    this.opMode = opMode;
    this.flowerServo1 = opMode.hardwareMap.get(Servo.class, "flowerServo1");
    this.flowerServo2 = opMode.hardwareMap.get(Servo.class, "flowerServo2");
    isOpen = false;
  }

  public void open(){
    flowerServo1.setPosition(OPEN);
    flowerServo2.setPosition(OPEN);
    isOpen = true;
  }

  public void close(){
    flowerServo1.setPosition(CLOSE);
    flowerServo2.setPosition(CLOSE);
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

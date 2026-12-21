package org.firstinspires.ftc.teamcode.tests;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


import org.firstinspires.ftc.teamcode.subsystems.FlowerIntake;


@TeleOp (name = "Flower Intake Test", group = "testing")
public class FlowerIntakeTest extends OpMode {
    private FlowerIntake flowerIntake;
    private boolean prevSq;


    public void init(){
        this.flowerIntake = new FlowerIntake(this);
        prevSq = false;
    }

    public void loop() {
        if(gamepad2.right_bumper){
            flowerIntake.open();
        }


        if(gamepad2.left_bumper){
            flowerIntake.close();
        }


        if(gamepad2.square && !prevSq){
            flowerIntake.toggle();
        }


        prevSq = gamepad2.square;
    }
}




package org.firstinspires.ftc.teamcode.subsystems;

public class PID {
    private double integral = 0;
    private double previousError = 0;
    private long previousTime = 0;
    public static double kF = 0.4;
    public static double kP = 0.001;
    public static double kI = 0;
    public static double kD = 0;
    private final int maxTPS = 2800;

    public double pid(double target, double current){
        target = clamp(-1,1,target);
        current = clamp(-1,1,current);

        double error = target - current;
        long currentTime = System.nanoTime(); // add elapsed time instead of this USE SOLVERS LIB
        double deltaTime = (currentTime-previousTime) / (1e9);
        if (previousTime == 0 || deltaTime <= 0){
            previousTime = currentTime;
            previousError = error;
            return 0;
        }

        double proportion = kP*error;
        double integralTerm = kI * integral;
        if (Math.abs(proportion + integralTerm) >= 0){
            integral += error*deltaTime;
            integralTerm = kI * integral;
        }
        double derivative = (error-previousError)/deltaTime;
        double derivativeTerm = kD*derivative;

        double output = kF * target + proportion + integralTerm + derivativeTerm;
        output = Math.max(-1,Math.min(1, output));
        previousError = error;
        previousTime = currentTime;
        return output;
    }

    public void reset(){
        integral = 0;
        previousError = 0;
        previousTime = 0;
    }

    public static double clamp(double min, double max, double val){
        return Math.max(min, Math.min(val,max));
    }

}

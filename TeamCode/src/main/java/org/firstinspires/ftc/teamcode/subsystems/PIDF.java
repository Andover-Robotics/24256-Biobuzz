package org.firstinspires.ftc.teamcode.subsystems;

public class PIDF {
    private double integral = 0;
    private double previousError = 0;
    private double previousMeasurement = 0;
    private double filteredDerivative = 0;
    private long previousTime = 0;
    public static double kF;
    public static double kP;
    public static double kI;
    public static double kD;
    private static double filterTime = 0.04;
    private final int MAX_OUT = 1;

    public PIDF(double kP, double kI, double kD, double kF){
      this.kP = kP;
      this.kI = kI;
      this.kD = kD;
      this.kF = kF;
    }

    public double calculate(double current, double target){
        target = clamp(-1,1,target);
        current = clamp(-1,1,current);

        double error = target - current;
        long currentTime = System.nanoTime();
        double deltaTime = (currentTime-previousTime) / (1e9);
        if (previousTime == 0 || deltaTime <= 0){
            previousTime = currentTime;
            previousError = error;
            previousMeasurement = current;
            filteredDerivative = 0;
            return clamp(-MAX_OUT, MAX_OUT, kF*target+kP*error);
        }

        double proportion = kP*error;

        double newIntegral = integral + error * deltaTime;
        double integralTerm = kI * newIntegral;

        double derivative = -(current-previousMeasurement)/deltaTime;
        double alpha = filterTime / (filterTime + deltaTime);
        filteredDerivative = alpha * filteredDerivative + (1-alpha) * derivative;
        double derivativeTerm = kD*filteredDerivative;

        double feedforward = kF * target;

        double outputNoIntegral = feedforward + proportion + derivativeTerm;
        double outputYesIntegral = outputNoIntegral + integralTerm;

        if (Math.abs(outputYesIntegral) <= MAX_OUT || (outputYesIntegral > MAX_OUT && error < 0) || (outputYesIntegral < -MAX_OUT && error > 0)){
          integral = newIntegral;
        }
        integralTerm = kI * integral;

        double output = feedforward + proportion + integralTerm + derivativeTerm;
        output = clamp(-MAX_OUT, MAX_OUT, output);
        previousError = error;
        previousTime = currentTime;
        previousMeasurement = current;
        return output;
    }

    public void reset(){
        integral = 0;
        previousError = 0;
        previousTime = 0;
        previousMeasurement = 0;
        filteredDerivative = 0;
    }

    public void setPIDF(double P, double I, double D, double F){
      kP = P;
      kI = I;
      kD = D;
      kF = F;
    }

    public static double clamp(double min, double max, double val){
        return Math.max(min, Math.min(val,max));
    }

}

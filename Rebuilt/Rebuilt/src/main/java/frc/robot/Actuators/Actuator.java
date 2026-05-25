package frc.robot.Actuators;

public abstract class Actuator {

    public abstract void stop();
    public abstract void breakMode();
    public abstract void setSpeed(double speed);
    public abstract void applyVoltage(double voltage);
    public abstract double getPosition();
    public abstract void setPosition(double position);
    public abstract void setRPM(double rpm);
    
}

package frc.robot.Actuators;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.controls.PositionVoltage;
import com.ctre.phoenix6.controls.StaticBrake;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.controls.VoltageOut;

public class Kraken extends Actuator {

    private TalonFX kraken; //declarar motor
    private final VelocityVoltage velocityControl = new VelocityVoltage(0);
    private final PositionVoltage request = new PositionVoltage(0);

    public Kraken(int canID){
        this.kraken = new TalonFX(canID); //inicializar motor
    }

    @Override 
    public void stop() {
        kraken.setControl(new NeutralOut()); //detiene el motor pero no pone fuerza para mantenerlo
    }

    @Override
    public void breakMode() {
        kraken.setControl(new StaticBrake()); //detiene el motor y aplica fuerza para mantenerlo en su lugar
    }

    @Override
    public void setSpeed(double speed) {
        kraken.setControl(new DutyCycleOut(speed)); //control de velocidad en porcentaje
    }

    @Override
    public void applyVoltage(double voltage) {
        kraken.setControl(new VoltageOut(voltage)); //control de voltaje
    }

    @Override
    public double getPosition() {
        return kraken.getPosition().getValueAsDouble(); //obtener posición del motor, double no existe en sparkmax
    }

    @Override
    public void setPosition(double position){
        kraken.setPosition(position); //control de posición
    }

    public void setPositionVoltage(double targetPosition, int slot){
        kraken.setControl(request.withPosition(targetPosition).withSlot(slot));

    }

    @Override
    public void setRPM(double rpm) {

        double rps = 60.0;
        kraken.setControl(velocityControl.withVelocity(rps));
    }

    public void applyConfig(TalonFXConfiguration config){
        kraken.getConfigurator().apply(config);
    }
    
}

package frc.robot.Mechanisms;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Actuators.Kraken; 
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class FlyWheels extends SubsystemBase {

    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken flyWheelMotor = new Kraken(constants.flyWheelMotorID); // ID del motor de los flywheels

    public FlyWheels(){
        TalonFXConfiguration flyWheelConfig = new TalonFXConfiguration();
        flyWheelConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive; 
        flyWheelConfig.Slot0.kP = 0.0; //P -configuración del PID para control de posición
        flyWheelConfig.Slot0.kI = 0.0; //I -configuración del PID para posición
        flyWheelConfig.Slot0.kD = 0.0; //D -configuración del PID para posición
        flyWheelConfig.Slot0.kA = 0.0; //A - Aceleración 
        flyWheelConfig.Slot0.kV = 0.0; //V - Velocidad                   <---
        flyWheelConfig.Slot0.kS = 0.0; //S - Fricción estática           <---
        flyWheelConfig.Slot0.kG = 0.0; //G - Gravedad
        flyWheelMotor.applyConfig(flyWheelConfig);
    }

    public void setFlyWheelRPM(double rpm){
        flyWheelMotor.setRPM(rpm); //control de velocidad de los flywheels
    }

    public void stopFlyWheels(){
        flyWheelMotor.stop(); //detiene los flywheels
    }


}


package frc.robot.Mechanisms;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Actuators.Kraken; 
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class Rollers extends SubsystemBase {
    
    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken rollersMotor = new Kraken(constants.rollersMotorID); // ID del motor de los rollers

    public Rollers(){
        TalonFXConfiguration rollersConfig = new TalonFXConfiguration();
        rollersConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive; 
        rollersConfig.Slot0.kP = 0.0; 
        rollersConfig.Slot0.kI = 0.0; 
        rollersConfig.Slot0.kD = 0.0; 
        rollersConfig.Slot0.kA = 0.0; 
        rollersConfig.Slot0.kV = 0.0; //V - Velocidad                   <---
        rollersConfig.Slot0.kS = 0.0; //S - Fricción estática           <---
        rollersConfig.Slot0.kG = 0.0; 
        rollersMotor.applyConfig(rollersConfig);
    }

    public void setRollersSpeed(double speed){
        rollersMotor.setSpeed(speed); //control de velocidad de los rollers
    }

    public void stopRollers(){
        rollersMotor.stop(); //detiene los rollers
    }


}

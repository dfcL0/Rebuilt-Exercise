package frc.robot.Mechanisms;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Actuators.Kraken; 
import com.ctre.phoenix6.signals.InvertedValue;

public class Turret extends SubsystemBase {

    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken turretMotor = new Kraken(constants.turretMotorID); // ID del motor del turret

    public Turret(){
        TalonFXConfiguration turretConfig = new TalonFXConfiguration();
        turretConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        turretConfig.Slot0.kP = 0.0; // <---
        turretConfig.Slot0.kI = 0.0;
        turretConfig.Slot0.kD = 0.0; // <---
        turretConfig.Slot0.kA = 0.0;
        turretConfig.Slot0.kV = 0.0;
        turretConfig.Slot0.kS = 0.0;
        turretConfig.Slot0.kG = 0.0; // <---
        turretMotor.applyConfig(turretConfig);

    }
    
    public void setTurretPosition(double position){
        turretMotor.setPosition(position); //control de posición del turret
    }

    public void stopTurret(){
        turretMotor.stop(); //detiene el motor del turret
    }

}

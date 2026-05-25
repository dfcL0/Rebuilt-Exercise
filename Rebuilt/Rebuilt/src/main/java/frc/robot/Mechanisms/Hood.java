package frc.robot.Mechanisms;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Actuators.Kraken; 
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class Hood extends SubsystemBase {

    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken hoodMotor = new Kraken(constants.hoodMotorID); // ID del motor del hood

    //constructor
    public Hood(){
        TalonFXConfiguration hoodConfig = new TalonFXConfiguration();
        hoodConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        hoodConfig.Slot0.kP = 0.0; 
        hoodConfig.Slot0.kI = 0.0;  
        hoodConfig.Slot0.kD = 0.0;
        hoodConfig.Slot0.kA = 0.0;
        hoodConfig.Slot0.kV = 0.0;
        hoodConfig.Slot0.kS = 0.0;
        hoodConfig.Slot0.kG = 0.0;
        hoodMotor.applyConfig(hoodConfig);
    }

    public void setHoodPosition(double position){
        hoodMotor.setPosition(position); //control de posición del hood
    }

    public void stopHood(){
        hoodMotor.stop(); //detiene el motor del hood
    }
}

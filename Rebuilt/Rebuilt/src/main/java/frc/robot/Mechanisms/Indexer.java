package frc.robot.Mechanisms;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Actuators.Kraken; 
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

public class Indexer extends SubsystemBase {

    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken indexerMotor1 = new Kraken(constants.indexerMotor1ID); //ID motor 1 indexer
    public final Kraken indexerMotor2 = new Kraken(constants.indexerMotor2ID); //ID motor 2 indexer

    public Indexer(){
        TalonFXConfiguration indexerConfig = new TalonFXConfiguration();
        indexerConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive; 
        indexerConfig.Slot0.kP = 0.0; 
        indexerConfig.Slot0.kI = 0.0; 
        indexerConfig.Slot0.kD = 0.0; 
        indexerConfig.Slot0.kA = 0.0; 
        indexerConfig.Slot0.kV = 0.0; //V - Velocidad                   <---
        indexerConfig.Slot0.kS = 0.0; //S - Fricción estática           <---
        indexerConfig.Slot0.kG = 0.0; 
        indexerMotor1.applyConfig(indexerConfig);
        indexerMotor2.applyConfig(indexerConfig);
    }

    public void setIndexer1Speed(double speed){
        indexerMotor1.setSpeed(speed); //control de velocidad del motor 1 del indexer
    }

    public void setIndexer2Speed(double speed){
        indexerMotor2.setSpeed(speed); //control de velocidad del motor 2 del indexer
    }

    public void stopIndexer1(){
        indexerMotor1.stop();  //detiene el motor 1 del indexer
    }

    public void stopIndexer2(){
        indexerMotor2.stop();  //detiene el motor 2 del indexer
    }

}

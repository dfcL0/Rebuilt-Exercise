package frc.robot.Mechanisms;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.configs.TalonFXConfiguration;

import com.ctre.phoenix6.signals.InvertedValue;
import frc.robot.Actuators.Kraken; //motors viene de mi carpeta Actuators, kraken es porque es el que voy a usar

public class Arm extends SubsystemBase {

    private final MechanismsConstants constants = new MechanismsConstants();
    public final Kraken armMotor = new Kraken(constants.armMotorID);

    //constructor
    public Arm(){
        TalonFXConfiguration armMotorConfig = new TalonFXConfiguration();
        armMotorConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive; //invierte el motor para que gire en la dirección correcta (normal)

        //slot 
        armMotorConfig.Slot0.kP = 0.0; //P -configuración del PID para control de posición
        armMotorConfig.Slot0.kI = 0.0; //I -configuración del PID para posición
        armMotorConfig.Slot0.kD = 0.0; //D -configuración del PID para posición
        armMotorConfig.Slot0.kA = 0.0; //A - Aceleración 
        armMotorConfig.Slot0.kV = 0.0; //V - Velocidad
        armMotorConfig.Slot0.kS = 0.0; //S - Fricción estática
        armMotorConfig.Slot0.kG = 0.0; //G - Gravedad
        armMotor.applyConfig(armMotorConfig); //configura el motor con la configuración definida
    }


    public void setArmSpeed(double speed){
        armMotor.setSpeed(speed); //control de velocidad del brazo
    }

    public void applyVoltage(double voltage){
        armMotor.applyVoltage(voltage); //control de voltaje del brazo
    }

    public void stopArm(){
        armMotor.stop(); //detiene el motor
    }

    public void breakArm(){
        armMotor.breakMode(); //aplica freno al motor
    }

    public void setArmPosition(double position){
        armMotor.setPosition(position); //control de posición del brazo
    }

    public double getArmPosition(){
        return armMotor.getPosition(); //obtiene la posición actual del brazo
    }

    public void setArmPositionVoltage(double targetPosition, int slot){
        armMotor.setPositionVoltage(targetPosition, slot); //control de posición con voltaje
    }

    public void setArmRPM(double rpm){
        armMotor.setRPM(rpm); //control de velocidad en RPM del brazo
    }


    
}

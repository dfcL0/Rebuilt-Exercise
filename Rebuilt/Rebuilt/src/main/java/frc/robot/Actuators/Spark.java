package frc.robot.Actuators;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark. SparkClosedLoopController;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

public class Spark extends Actuator {

        private SparkMax spark;
    private final RelativeEncoder encoder;
    private final SparkClosedLoopController pidController;

    public Spark(int deviceID){
        this.spark = new SparkMax (deviceID, MotorType.kBrushless);
        this.encoder = spark.getEncoder(); //necesita encoder porque esta por separado, kraken ya lo tiene integrado
        this.pidController = spark.getClosedLoopController();
    }

    @Override
    public void stop() {
        spark.stopMotor();
    }

    @Override
    public void breakMode() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.idleMode(IdleMode.kBrake);
        spark.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    @Override
    public void setSpeed(double speed){
        spark.set(speed); 
    }

    @Override
    public void applyVoltage(double voltage){
        spark.setVoltage(voltage);
    }

    @Override
    public double getPosition(){
        return encoder.getPosition();
    }

    @Override
    public void setPosition(double position){
        encoder.setPosition(position);
    }

    @Override
    public void setRPM(double rpm){
        pidController.setReference(rpm, ControlType.kVelocity);
    }

    
    
}

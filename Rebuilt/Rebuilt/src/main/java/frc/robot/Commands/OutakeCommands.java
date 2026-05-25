package frc.robot.Commands;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Mechanisms.FlyWheels;
import frc.robot.Mechanisms.Hood;
import frc.robot.Mechanisms.Turret;

public class OutakeCommands {
    
    // controlar outake con solo una orden
    public static Command moveOutake (FlyWheels flyWheels, Hood hood,Turret turret, double rpm, double positionHood, double positionTurret){
        return Commands.run(() -> {
            flyWheels.setFlyWheelRPM(rpm); //control flywheels con RPM
            hood.setHoodPosition(positionHood); //control de posición del hood
            turret.setTurretPosition(positionTurret); //control de posición del turret
        }, flyWheels, hood, turret).finallyDo(() -> { //cuando se termine el comando, se detienen los subsistemas
            flyWheels.stopFlyWheels();    // detener flywheels
            hood.stopHood();              // detener hood
            turret.stopTurret();});       // detener turret
    }
}

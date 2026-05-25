package frc.robot.Commands;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.Mechanisms.Indexer;

public class IndexCommands {

    // mover indexer normal, ambos motores para adentro
    public static Command runIndexerIn(Indexer indexer, double speed){
        return Commands.run(() -> {
            indexer.setIndexer1Speed(speed); 
            indexer.setIndexer2Speed(speed);}, indexer).finallyDo(() -> {indexer.stopIndexer1(); indexer.stopIndexer2();});
    }

    //desactascar indexer, uno para adentro y otro para afuera
    public static Command runIndexerOut(Indexer indexer, double speed){
        return Commands.run (() -> {
            indexer.setIndexer1Speed(speed); 
            indexer.setIndexer2Speed(-speed);}, indexer).finallyDo(() -> {indexer.stopIndexer1(); indexer.stopIndexer2();});
    }   

}

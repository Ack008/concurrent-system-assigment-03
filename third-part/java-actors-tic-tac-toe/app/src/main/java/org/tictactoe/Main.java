package org.tictactoe;
import org.tictactoe.Controller.OrganizerActor;
import org.apache.pekko.actor.ActorSystem;
import org.apache.pekko.actor.ActorRef;
import org.tictactoe.Messages.OrganizerMessage;
public class Main {
    public static void main(String[] args) {
        ActorSystem system = ActorSystem.create("TicTacToeSystem");
        ActorRef organizer = system.actorOf(OrganizerActor.props(), "organizer");
        int m = 3; // Number of players is 2^m
        organizer.tell(new OrganizerMessage.StartTournamentMSG(m), ActorRef.noSender());
    }
}

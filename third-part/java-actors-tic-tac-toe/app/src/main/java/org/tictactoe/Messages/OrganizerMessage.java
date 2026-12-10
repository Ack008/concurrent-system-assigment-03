package org.tictactoe.Messages;
import org.tictactoe.Controller.OrganizerActor;
import org.tictactoe.model.*;
import org.apache.pekko.actor.ActorRef;
public class OrganizerMessage {
   public static record StartTournamentMSG(int m) {}
   public static record StartGameMSG(Tictactoe game, ActorRef opponent) {}
   public static record PlayerMove() {}
   public static record InitializePlayerActorMSG(ActorRef organizer) {}
   public static record PlayerWinMSG(ActorRef player) {}
}
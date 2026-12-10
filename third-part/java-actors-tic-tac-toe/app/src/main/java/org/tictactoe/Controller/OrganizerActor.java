package org.tictactoe.Controller;
import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.Props;
import org.tictactoe.Messages.OrganizerMessage;
import org.apache.pekko.actor.ActorRef;
import java.util.Set;
import java.util.HashSet;
import org.tictactoe.model.*;
public class OrganizerActor extends AbstractActor {
    private int numberOfPlayersInTournament;
    private Set<ActorRef> playerActors;
    public static Props props() {
        return Props.create(OrganizerActor.class);
    }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
                    .match(OrganizerMessage.StartTournamentMSG.class, this::startTournament)
                    .match(OrganizerMessage.PlayerWinMSG.class, this::handlePlayerWin)
                .build();
    }
    void handlePlayerWin(OrganizerMessage.PlayerWinMSG message) {
        ActorRef winner = message.player();
        System.out.println("Player " + winner.path().name() + " wins!");
        playerActors.add(winner);
        if(playerActors.size() == numberOfPlayersInTournament / 2) {
            numberOfPlayersInTournament /= 2;
            if (numberOfPlayersInTournament == 1) {
                System.out.println("Tournament Winner: " + winner.path().name());
                getContext().getSystem().terminate();
            } else {
                beginRound();
            }
        } 
    }
    void beginRound() {
        while (!playerActors.isEmpty()) {
            
            ActorRef player1 = playerActors.iterator().next();
            playerActors.remove(player1);
            ActorRef player2 = playerActors.iterator().next();
            playerActors.remove(player2);
            Tictactoe game = new Tictactoe();
            player1.tell(new OrganizerMessage.StartGameMSG(game, player2), getSelf());
            player2.tell(new OrganizerMessage.StartGameMSG(game, player1), getSelf());
            player1.tell(new OrganizerMessage.PlayerMove(), getSelf());
            System.out.println("Starting game between " + player1.path().name() + " and " + player2.path().name());
        }
    }
    void startTournament(OrganizerMessage.StartTournamentMSG message) {
        int exponent = message.m();
        if (exponent < 1 || exponent > 30) {
            throw new IllegalArgumentException("Tournament exponent must be between 1 and 30");
        }
        numberOfPlayersInTournament = 1 << exponent;
        playerActors = new HashSet<>();
        for (int i = 0; i < numberOfPlayersInTournament; i++) {
            ActorRef playerActor = getContext().actorOf(PlayerActor.props(), "playerActor" + i);
            playerActors.add(playerActor);
            playerActor.tell(new OrganizerMessage.InitializePlayerActorMSG(getSelf()), getSelf());
        }
        beginRound();
    }
    
}

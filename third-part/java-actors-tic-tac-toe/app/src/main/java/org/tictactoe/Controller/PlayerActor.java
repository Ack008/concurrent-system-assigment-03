package org.tictactoe.Controller;
import org.apache.pekko.actor.AbstractActor;
import org.apache.pekko.actor.Props;
import org.tictactoe.Messages.OrganizerMessage;
import org.tictactoe.model.Tictactoe;
import org.tictactoe.model.Player;
import org.apache.pekko.actor.*;
public class PlayerActor extends AbstractActor {
    private Tictactoe game;
    private Player player;
    private ActorRef organizerActor;
    private ActorRef opponent;
    public static Props props() {
        return Props.create(PlayerActor.class);
        }

    @Override
    public Receive createReceive() {
        return receiveBuilder()
                .match(OrganizerMessage.StartGameMSG.class, this::startGame)
                .match(OrganizerMessage.PlayerMove.class, this::handlePlayerMove)
                .match(OrganizerMessage.InitializePlayerActorMSG.class, (msg) -> {
                    this.organizerActor = msg.organizer();
                })
                .build();
    }

    void startGame(OrganizerMessage.StartGameMSG message) {
        this.game = message.game();
        this.player = new Player(game, getSelf().path().name());
        this.opponent = message.opponent();
    }
    void handlePlayerMove(OrganizerMessage.PlayerMove message) {
        if (player != null) {
            if (player.makeMove()) {
                if (game.isBoardFull()) {
                    System.out.println("Game between " + getSelf().path().name() + " and " + opponent.path().name() + " ended in a draw.");
                    Tictactoe rematch = new Tictactoe();
                    opponent.tell(new OrganizerMessage.StartGameMSG(rematch, getSelf()), getSelf());
                    getSelf().tell(new OrganizerMessage.StartGameMSG(rematch, opponent), getSelf());
                    System.out.println("Replaying game between " + opponent.path().name() + " and " + getSelf().path().name());
                    opponent.tell(new OrganizerMessage.PlayerMove(), getSelf());
                } else {
                    char winner = game.checkWinner();
                    if (winner != '\0') {
                        organizerActor.tell(new OrganizerMessage.PlayerWinMSG(getSelf()), getSelf());
                    }
                }
            }else {
                System.out.println(getSelf().path().name() + " made a move.");
                opponent.tell(new OrganizerMessage.PlayerMove(), getSelf());
            }
        }
    }
}

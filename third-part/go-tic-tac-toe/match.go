package main
import (
	"fmt"
)
type MsgType int
const (
	CanMove MsgType = iota
	Over
)
func disputeMatch(player1, player2 string, winner chan string) {
	ticTacToe := NewTictactoe()
	ch := make(chan MsgType)
	fmt.Printf("Match between %s and %s\n", player1, player2)
	go play(player1, player2, ticTacToe, ch, winner)
	go play(player2, player1, ticTacToe, ch, winner)
	ch <- CanMove
}

func play(playerID, opponentID string, game *Tictactoe, ch chan MsgType, winner chan string) {
	player := NewPlayer(game, playerID)
	fmt.Printf("%s is playing with strategy %s\n", player.id, player.kind)
	isOver := false
	for !isOver {
		msg := <-ch
		switch msg {
		case CanMove:
			isOver = player.MakeMove()
			isDraw := game.IsDraw()
			if isDraw {
				fmt.Printf("Match between %s and %s ended in a draw\n", playerID, opponentID)
				go disputeMatch(playerID, opponentID, winner)
				isOver = true
				ch <- Over
			} else if isOver {
				winner <- player.id
				ch <- Over
			} else {
				ch <- CanMove
			}
		case Over:
			isOver = true
		}
	}
	
}
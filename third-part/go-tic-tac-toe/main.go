package main

import (
    "fmt"
)

func main(){
    m := 2
	currentRound := 0
	numberOfPlayers := 1 << m
	players := make([]string, numberOfPlayers)
	for i := 0; i < numberOfPlayers; i++ {
		players[i] = fmt.Sprintf("Player %d", i+1)
	}
    fmt.Println("Number of players:", numberOfPlayers)
	
	for numberOfPlayers > 1 {
		fmt.Println("Players of the", currentRound, "th match:", players)
		ch := make(chan string)
		for i := 0; i < numberOfPlayers - 1; i += 2 {
			go disputeMatch(players[i], players[i+1], ch)
		}
		winners := make([]string, 0,numberOfPlayers/2)
		for len(winners) < numberOfPlayers/2 {
			winner := <-ch
			fmt.Println("Winner of the", currentRound, "th match:", winner)
			winners = append(winners, winner)
		}
		players = winners
		numberOfPlayers /= 2
		currentRound++
	}
	fmt.Println("Winner is:", players[0])
}
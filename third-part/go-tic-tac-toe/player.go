package main

import (
	"math"
	"math/rand/v2"
)

type GameType int

const (
	Random GameType = iota
	Optimal
)

func (t GameType) String() string {
	if t == Random {
		return "RANDOM"
	}
	return "OPTIMAL"
}

type move struct{ row, col int }

type Player struct {
	game *Tictactoe
	id   string
	kind GameType
}

func NewPlayer(game *Tictactoe, id string) *Player {
	kind := Random
	if rand.IntN(2) == 1 {
		kind = Optimal
	}
	return NewPlayerWithType(game, id, kind)
}

func NewPlayerWithType(game *Tictactoe, id string, kind GameType) *Player {
	return &Player{game: game, id: id, kind: kind}
}

func (p *Player) Kind() GameType { return p.kind }

func (p *Player) MakeMove() bool {
	if p.game.IsOver() {
		return true
	}
	switch p.kind {
	case Random:
		p.makeRandomMove()
	case Optimal:
		p.makeOptimalMove()
	}
	return p.game.IsOver()
}

func emptyCells(g *Tictactoe) []move {
	var cells []move
	b := g.Board()
	for r := 0; r < 3; r++ {
		for c := 0; c < 3; c++ {
			if b[r][c] == Empty {
				cells = append(cells, move{r, c})
			}
		}
	}
	return cells
}

func (p *Player) makeRandomMove() {
	cells := emptyCells(p.game)
	m := cells[rand.IntN(len(cells))]
	p.game.MakeMove(m.row, m.col)
}

func (p *Player) makeOptimalMove() {
	me := p.game.CurrentPlayer()
	bestScore := math.MinInt
	var best move
	for _, m := range emptyCells(p.game) {
		next := *p.game // copia per valore: nessun "undo" da gestire
		next.MakeMove(m.row, m.col)
		if score := minimax(next, me, 1); score > bestScore {
			bestScore, best = score, m
		}
	}
	if !p.game.MakeMove(best.row, best.col) {
		panic("the selected move is no longer available")
	}
}

// minimax: g is a copy of the game state, maximizing is the player we want to maximize the score for, depth is the current depth in the game tree.
func minimax(g Tictactoe, maximizing Mark, depth int) int {
	if w := g.Winner(); w != Empty {
		if w == maximizing {
			return 10 - depth
		}
		return depth - 10
	}
	if g.IsBoardFull() {
		return 0
	}
	isMax := g.CurrentPlayer() == maximizing
	best := math.MaxInt
	if isMax {
		best = math.MinInt
	}
	// No allocation: g is a copy of the game state, so we can modify it directly.
	for r := 0; r < 3; r++ {
		for c := 0; c < 3; c++ {
			if g.board[r][c] != Empty {
				continue
			}
			next := g
			next.MakeMove(r, c)
			score := minimax(next, maximizing, depth+1)
			if isMax {
				best = max(best, score)
			} else {
				best = min(best, score)
			}
		}
	}
	return best
}

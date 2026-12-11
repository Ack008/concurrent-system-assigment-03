// Package model contiene la logica pura del gioco: nessuna dipendenza dagli attori.
package main


// Mark è il contenuto di una cella (equivalente del char Java, con '\0' = Empty).
type Mark byte

const (
	Empty Mark = 0
	X     Mark = 'X'
	O     Mark = 'O'
)

func (m Mark) Opponent() Mark {
	if m == X {
		return O
	}
	return X
}

func (m Mark) String() string {
	if m == Empty {
		return "."
	}
	return string(m)
}

// lines elenca le 8 combinazioni vincenti (3 righe, 3 colonne, 2 diagonali).
var lines = [8][3][2]int{
	{{0, 0}, {0, 1}, {0, 2}}, {{1, 0}, {1, 1}, {1, 2}}, {{2, 0}, {2, 1}, {2, 2}},
	{{0, 0}, {1, 0}, {2, 0}}, {{0, 1}, {1, 1}, {2, 1}}, {{0, 2}, {1, 2}, {2, 2}},
	{{0, 0}, {1, 1}, {2, 2}}, {{0, 2}, {1, 1}, {2, 0}},
}

// Tictactoe contiene solo array (nessun puntatore/slice): copiarlo per valore
// ne fa una copia profonda, comodo per il minimax.
type Tictactoe struct {
	board   [3][3]Mark
	current Mark
}

func NewTictactoe() *Tictactoe { return &Tictactoe{current: X} }

// MakeMove gioca nella cella indicata. Ritorna false se la mossa non è valida.
func (g *Tictactoe) MakeMove(row, col int) bool {
	if row < 0 || row >= 3 || col < 0 || col >= 3 || g.board[row][col] != Empty {
		return false
	}
	g.board[row][col] = g.current
	g.current = g.current.Opponent()
	return true
}

// Winner ritorna X, O oppure Empty se non ha ancora vinto nessuno.
func (g *Tictactoe) Winner() Mark {
	for _, l := range lines {
		a, b, c := g.board[l[0][0]][l[0][1]], g.board[l[1][0]][l[1][1]], g.board[l[2][0]][l[2][1]]
		if a != Empty && a == b && b == c {
			return a
		}
	}
	return Empty
}

func (g *Tictactoe) IsBoardFull() bool {
	for _, row := range g.board {
		for _, c := range row {
			if c == Empty {
				return false
			}
		}
	}
	return true
}

func (g *Tictactoe) IsDraw() bool { return g.Winner() == Empty && g.IsBoardFull() }

// IsOver: partita finita per vittoria o pareggio.
func (g *Tictactoe) IsOver() bool { return g.Winner() != Empty || g.IsBoardFull() }

func (g *Tictactoe) CurrentPlayer() Mark { return g.current }

// Board ritorna una COPIA della scacchiera (in Java getBoard() esponeva l'array interno).
func (g *Tictactoe) Board() [3][3]Mark { return g.board }



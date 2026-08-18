package strategies;

import models.Board;
import models.Cell;
import models.Player;

public interface GameWinningStategy {
    boolean checkWinner(Board board, Player lastMovePlayer, Cell moveCell);
}

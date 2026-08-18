package strategies;

import models.Board;
import models.CellState;
import models.Move;
import models.Player;

public class RandomBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move decideMove(Player player, Board board) {

        for(int i = 0; i < board.getBoard().size(); i++) {
            for(int j = 0; j < board.getBoard().size(); j++) {
                if(board.getBoard().get(i).get(j).getCellState().equals(CellState.EMPTY)) {
                    return new Move(player, board.getBoard().get(i).get(j));
                }
            }
        }
        return null;
    }
}

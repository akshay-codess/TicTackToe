package strategies;

import models.Board;
import models.Cell;
import models.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class OrderOneGameWinningStrategy implements GameWinningStategy{

    private List<HashMap<Character, Integer>> rowSymbolCounts = new ArrayList<>();
    private List<HashMap<Character, Integer>> colSymbolCounts = new ArrayList<>();
    private HashMap<Character, Integer> topLeftDiaSymCounts = new HashMap<>();
    private HashMap<Character, Integer> topRightDiaSymCounts = new HashMap<>();


    public OrderOneGameWinningStrategy(int dimension) {
        for(int i = 0; i < dimension; i++) {
            rowSymbolCounts.add(new HashMap<>());
            colSymbolCounts.add(new HashMap<>());
        }
    }
    public boolean isCellOnTopLeftDiag(int row, int col) { return row == col;}

    public boolean isCellOnTopRightDiag(int row, int col, int dimension) { return row + col == dimension - 1;}

    @Override
    public boolean checkWinner(Board board, Player lastMovePlayer, Cell moveCell) {
        char symbol = moveCell.getPlayer().getaSymbol();
        int row = moveCell.getRow();
        int col = moveCell.getCol();
        int dimension = board.getBoard().size();

        if(!rowSymbolCounts.get(row).containsKey(symbol)) {
            rowSymbolCounts.get(row).put(
                    symbol,
                    0
            );
        }
        rowSymbolCounts.get(row).put(
                symbol,
                rowSymbolCounts.get(row).get(symbol) + 1
        );
        if(!colSymbolCounts.get(col).containsKey(symbol)) {
            colSymbolCounts.get(col).put(
                    symbol,
                    0
            );
        }
        colSymbolCounts.get(col).put(
                symbol,
                colSymbolCounts.get(col).get(symbol) + 1
        );
        if(isCellOnTopRightDiag(row, col, dimension)) {
            if(!topRightDiaSymCounts.containsKey(symbol)) {
                topRightDiaSymCounts.put(
                        symbol,
                        0
                );
            }
            topRightDiaSymCounts.put(
                    symbol,
                    topRightDiaSymCounts.get(symbol) + 1
            );
        }
        if(isCellOnTopLeftDiag(row, col)) {
            if(!topLeftDiaSymCounts.containsKey(symbol)) {
                topLeftDiaSymCounts.put(
                        symbol,
                        0
                );
            }
            topLeftDiaSymCounts.put(
                    symbol,
                    topLeftDiaSymCounts.get(symbol) + 1
            );
        }

        if(rowSymbolCounts.get(row).get(symbol) == dimension ||
                colSymbolCounts.get(col).get(symbol) == dimension
        ) {
            return true;
        }
        if(isCellOnTopRightDiag(row, col, dimension) && topRightDiaSymCounts.get(symbol) == dimension) {
            return true;
        }
        if(isCellOnTopLeftDiag(row, col) && topLeftDiaSymCounts.get(symbol) == dimension) {
            return true;
        }

        return false;
    }
}

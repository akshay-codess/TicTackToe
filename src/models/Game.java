package models;

import exceptions.InvalidGameConstructionParametersException;
import strategies.GameWinningStategy;
import strategies.OrderOneGameWinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private GameStatus gameStatus;
    private int nextPlayerIndex;
    private GameWinningStategy gameWinningStategy;
    private Player winner;

    private static Builder builder;

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setGameWinningStategy(GameWinningStategy gameWinningStategy) {
        this.gameWinningStategy = gameWinningStategy;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public Game() {
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public void undo(){}

    public void makNextMove(){
        Player toMovePlayer = players.get(nextPlayerIndex);
        System.out.println("It is " + toMovePlayer.getName() + "'s turn.");

        Move move = toMovePlayer.decideMove(this.board);

        //validate the move

        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        System.out.println("Move happened ar: " + row + " " + col + ".");

        //update board
        board.getBoard().get(row).get(col).setCellState(CellState.FILLED);
        board.getBoard().get(row).get(col).setPlayer(toMovePlayer);

        Move finalMove = new Move(
                toMovePlayer,
                board.getBoard().get(row).get(col)
        );

        this.moves.add(finalMove);

        //check the winner
        if(gameWinningStategy.checkWinner(board, toMovePlayer, finalMove.getCell())){
            gameStatus = GameStatus.ENDED;
            winner =  toMovePlayer;
        }
        nextPlayerIndex += 1;
        nextPlayerIndex %= players.size();

    }

    public void displayBoard(){
        board.display();
    }

    public static class Builder{

        private List<Player> players;

        private int dimension;


        public Builder(){
        }
        public Builder(List<Player> players, int dimension) {
            this.players = players;
            this.dimension = dimension;
        }


        public int getDimension() {
            return dimension;
        }

        public Builder setDimension(int dimension) {
            this.dimension = dimension;
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }


        public List<Player> getPlayers() {
            return players;
        }

        private boolean valid() throws InvalidGameConstructionParametersException {
            if(this.dimension < 3) {
                throw new InvalidGameConstructionParametersException(
                        "Dimension cannot be less than 3"
                );
            }
            if(this.players.size() != this.dimension - 1) {
                throw new InvalidGameConstructionParametersException(
                        "Number of players must me Dimension - 1"
                );
            }
            // TODO:: Add more validation
            // validate two different players have same symbol
            // validate that there could be only one bot
            return true;
        }


        public Game build() throws InvalidGameConstructionParametersException {
            try {
                valid();

            } catch (Exception e) {
                throw new InvalidGameConstructionParametersException(e.getMessage());
            }
            Game game = new Game();
            game.setGameStatus(GameStatus.IN_PROGRESS);
            game.setPlayers(players);
            game.setMoves(new ArrayList<>());
            game.setBoard(new Board(dimension));
            game.setNextPlayerIndex(0);
            game.setGameWinningStategy(new OrderOneGameWinningStrategy(dimension));
            return game;
//            game
        }
    }
}

package no.uib.inf101.tetris;

import javax.swing.JFrame;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.tetris.model.TetrisBoard;
import no.uib.inf101.tetris.model.TetrisModel;

import no.uib.inf101.tetris.view.TetrisView;


public class TetrisMain {

  public static final String WINDOW_TITLE = "INF101 Tetris";
  
  public static void main(String[] args) {
    TetrisBoard board = new TetrisBoard(15, 10);

    board.set(new CellPosition(0, 0), 'g');
    board.set(new CellPosition(0, board.cols()-1), 'y');
    board.set(new CellPosition(board.rows()-1, 0), 'r');
    board.set(new CellPosition(board.rows()-1, board.cols()-1), 'b');

    TetrisModel model = new TetrisModel(board);
    TetrisView view = new TetrisView(model);

    JFrame frame = new JFrame(WINDOW_TITLE);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    frame.setContentPane(view);
    
    frame.pack();
    frame.setVisible(true);
  }
  
}

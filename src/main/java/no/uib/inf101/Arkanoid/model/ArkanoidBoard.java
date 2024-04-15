package no.uib.inf101.Arkanoid.model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.Grid;
import no.uib.inf101.grid.GridCell;

public class ArkanoidBoard extends Grid<CellContent> {


    // private static final List<Color> listOfColors = new ArrayList<> //Lagre fargene i et enum istedenfor?
    //     (Arrays.asList(
    //         Color.decode("#CB4154"), //Red
    //         Color.decode("#50C878"), //Green
    //         Color.decode("#FED85D"), //Yellow
    //         Color.PINK, 
    //         Color.decode("#56A0D3"), //Blue 
    //         Color.decode("#8806CE"), //Purple 
    //         Color.decode("#77B5FE"), //DarkBlue 
    //         Color.decode("#FF9933"))); //Orange
    

    public ArkanoidBoard(int rows, int cols) {
        super(rows, cols, CellContent.EMPTY);
    }


}

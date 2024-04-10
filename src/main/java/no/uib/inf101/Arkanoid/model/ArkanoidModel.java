package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public class ArkanoidModel implements ViewableArkanoidModel {

    private ArkanoidBoard board;

    public ArkanoidModel(ArkanoidBoard board) {
        this.board = board;
    }

    @Override
    public GridDimension getDimension() {
        return board;
    }

    @Override
    public Iterable<GridCell<Color>> getTilesOnBoard() {
        return board;
    }

    // @Override
    // public Iterable<GridCell<Color>> getTilesOnBrick() {
    //     return brick;
    // }
    
}

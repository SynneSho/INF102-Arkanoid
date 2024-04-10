package no.uib.inf101.Arkanoid.model;

import java.awt.Color;

import no.uib.inf101.Arkanoid.view.ViewableArkanoidModel;
import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;
import no.uib.inf101.grid.GridDimension;

public class ArkanoidModel implements ViewableArkanoidModel {

    private ArkanoidBoard board;
    private Brick brick;

    public ArkanoidModel(ArkanoidBoard board, Brick brick) {
        this.board = board;
        this.brick = brick;
    }

    @Override
    public GridDimension getDimension() {
        return board;
    }

    @Override
    public Iterable<GridCell<Color>> getTilesOnBoard() {
        return board;
    }

    @Override
    public Iterable<GridCell<Color>> getTilesOnBrick() {
        return brick;
    }
    
}

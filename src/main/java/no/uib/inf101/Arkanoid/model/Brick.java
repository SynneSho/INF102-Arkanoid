package no.uib.inf101.Arkanoid.model;

import java.util.ArrayList;
import java.util.Iterator;

import no.uib.inf101.grid.CellPosition;
import no.uib.inf101.grid.GridCell;


/**
 * Represents a brick in the ArkanoidGame.
 * Each brick has a cellContent that identify the type of 
 * brick, a position and size.
 */

public class Brick implements Iterable<GridCell<CellContent>>{

    private final CellPosition pos;
    private final int size;
    private CellContent cellContent;


    /**
     * Constructs a brick with the default value basic_brick,
     * placed at the given position
     * 
     * @param pos The position of the Brick on the Arkanoid board
     */
    public Brick(CellPosition pos){
        this.pos = pos;
        this.cellContent = CellContent.BASIC_BRICK;
        this.size = 2;
    }


    @Override
    public Iterator<GridCell<CellContent>> iterator() {
        ArrayList<GridCell<CellContent>> list = new ArrayList<>();
        for (int i = 0; i < this.size; i++) {
            CellPosition cp = new CellPosition(this.pos.row(), this.pos.col() + i);
            list.add(new GridCell<CellContent>(cp, this.cellContent));
        }
        return list.iterator();
    }


    /**
     * Updates the {@link CellContent} on the brick that is hit.
     * 
     * @param brick
     */
    public void changeContent() {
        if (this.getContent() == CellContent.BASIC_BRICK) {
            this.setContent(CellContent.EMPTY);
        }
        else if (this.getContent() == CellContent.STRONG_BRICK) {
            this.setContent(CellContent.BASIC_BRICK);
        }
        else if (this.getContent() == CellContent.STRONGER_BRICK) {
            this.setContent(CellContent.STRONG_BRICK);
        }
    }



    public CellPosition getPos(){
        return this.pos;
    }

    public CellContent getContent() {
        return this.cellContent;
    }

    public void setContent(CellContent newContent) {
        this.cellContent = newContent;
    }

    public int getSize() {
        return this.size;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((pos == null) ? 0 : pos.hashCode());
        result = prime * result + size;
        result = prime * result + ((cellContent == null) ? 0 : cellContent.hashCode());
        return result;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Brick other = (Brick) obj;
        if (pos == null) {
            if (other.pos != null)
                return false;
        } else if (!pos.equals(other.pos))
            return false;
        if (size != other.size)
            return false;
        if (cellContent != other.cellContent)
            return false;
        return true;
    }

    
}

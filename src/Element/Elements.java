package Element;

import java.awt.*;
import java.util.ArrayList;

public abstract class Elements {
    private final ElementName name;
    private final Color color;
    private int row,column;

    private boolean firstMove=true;

    public Elements(ElementName name,Color color,int row,int column){
        this.name=name;
        this.color=color;
        this.row=row;
        this.column=column;
    }

    public abstract boolean allowedCells(int selectedRow,int selectedColumn);
    public abstract boolean kingCheck(int kingRow,int kingColumn);
    public abstract boolean blankCheck(int selectedRow,int selectedColumn);
    public abstract boolean checkMate(int kingRow,int kingColumn);

    public ElementName getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public boolean getFirstMove(){
        return firstMove;
    }

    public void setFirstMoveValue(){
        if(firstMove){
            firstMove=false;
        }
    }
}

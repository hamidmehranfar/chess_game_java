package Element;

import java.awt.*;

public class Queen extends Elements{

    public Queen(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        Bishop tempBishop=new Bishop(null,super.getColor(),super.getRow(),super.getColumn());
        Rook tempRook=new Rook(null,super.getColor(),super.getRow(),super.getColumn());
        return tempBishop.allowedCells(selectedRow, selectedColumn) || tempRook.allowedCells(selectedRow, selectedColumn);
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        Bishop tempBishop=new Bishop(null,super.getColor(),super.getRow(),super.getColumn());
        Rook tempRook=new Rook(null,super.getColor(),super.getRow(),super.getColumn());
        return tempBishop.kingCheck(kingRow,kingColumn) || tempRook.kingCheck(kingRow,kingColumn);
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        if(super.getRow()==selectedRow || super.getColumn()==selectedColumn){
            Rook tempRook=new Rook(null,super.getColor(),super.getRow(),super.getColumn());
            return tempRook.blankCheck(selectedRow,selectedColumn);
        }
        else{
            Bishop tempBishop=new Bishop(null,super.getColor(),super.getRow(),super.getColumn());
            return tempBishop.blankCheck(selectedRow,selectedColumn);
        }
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        if(super.getRow()==super.getRow() || super.getColumn()==super.getColumn()){
            Rook tempRook=new Rook(null,super.getColor(),super.getRow(),super.getColumn());
            return tempRook.checkMate(kingRow,kingColumn);
        }
        else if(Math.abs(super.getRow()-kingRow)==Math.abs(super.getColumn()-kingColumn)){
            Bishop tempBishop=new Bishop(null,super.getColor(),super.getRow(),super.getColumn());
            return tempBishop.checkMate(kingRow,kingColumn);
        }

        return false;
    }
}

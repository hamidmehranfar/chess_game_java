package Element;

import Game.GamePart;
import static Game.GamePart.rules;

import java.awt.*;

public class Pawn extends Elements {

    public Pawn(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        if(selectedColumn==super.getColumn() && selectedRow==super.getRow()-2){
            if(super.getFirstMove()){
                return true;
            }
            else{
                return false;
            }
        }
        else if(selectedColumn==super.getColumn() && selectedRow==super.getRow()-1){
            return true;
        }
        else if(selectedRow==super.getRow()-1 && (selectedColumn==super.getColumn()+1 || selectedColumn==super.getColumn()-1)){
            return true;
        }
        else return false;
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        return (super.getRow() == kingRow - 1 && (super.getColumn() == kingColumn - 1 || super.getColumn() == kingColumn + 1));
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        if(selectedRow==super.getRow()-2 && selectedColumn==super.getColumn()) {
            int rowStart=super.getRow()-1;

            if (super.getFirstMove()) {
                for (int i = 0; i < 2; i++) {
                    if (GamePart.elements[rowStart][selectedColumn] != null) {
                        return false;
                    }
                    rowStart--;
                }
                super.setFirstMoveValue();
            }
        }
        return true;
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        return rules.checkBishopsAvoidMate(super.getRow(),super.getColumn(),false) |
                rules.checkKnightAvoidMate(super.getRow(),super.getColumn()) | rules.checkRookAvoidMate(super.getRow(),super.getColumn(),false) |
                rules.checkQueenAvoidMate(super.getRow(),super.getColumn()) | rules.checkKingAvoidMate() |
                rules.checkPawnsAvoidMate(super.getRow(),super.getColumn());
    }
}

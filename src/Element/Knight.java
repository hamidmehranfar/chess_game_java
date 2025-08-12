package Element;

import java.awt.*;
import static Game.GamePart.rules;

public class Knight extends Elements{

    public Knight(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        if((selectedRow==super.getRow()-1 || selectedRow==super.getRow()+1) && (selectedColumn==super.getColumn()-2 || selectedColumn==super.getColumn()+2)){
            return true;
        }
        else if((selectedColumn==super.getColumn()+1 || selectedColumn==super.getColumn()-1) && (selectedRow==super.getRow()-2 || selectedRow==super.getRow()+2)){
            return true;
        }
        return false;
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        if((super.getRow()==kingRow-1 || super.getRow()==kingRow+1) && (super.getColumn()==kingColumn-2 || super.getColumn()==kingColumn+2)){
            return true;
        }
        else if((super.getRow()==kingRow-2 || super.getRow()==kingRow+2) && (super.getColumn()==kingColumn-1 || super.getColumn()==kingColumn+1)){
            return true;
        }
        return false;
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        return true;
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        return rules.checkBishopsAvoidMate(super.getRow(),super.getColumn(),false) |
                rules.checkRookAvoidMate(super.getRow(),super.getColumn(),false)
                | rules.checkKnightAvoidMate(super.getRow(),super.getColumn())
                | rules.checkQueenAvoidMate(super.getRow(),super.getColumn())
                | rules.checkPawnsAvoidMate(super.getRow(),super.getColumn()) | rules.checkKingAvoidMate();
    }
}

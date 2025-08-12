package Element;

import Game.GamePart;
import java.awt.*;
import static Game.GamePart.rules;

public class Rook extends Elements{

    public Rook(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        if(selectedRow==super.getRow() || selectedColumn==super.getColumn()){
            if(super.getFirstMove()){
                setFirstMoveValue();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        int rowIncrease=1,columnIncrease=1;
        int rookRow=super.getRow();
        int rookColumn=super.getColumn();

        if (rookRow>kingRow){
            rowIncrease*=-1;
        }

        if (rookColumn>kingColumn){
            columnIncrease*=-1;
        }

        if(rookRow==kingRow){
            rookColumn+=columnIncrease;
            while(rookColumn!=kingColumn){
                if(GamePart.elements[rookRow][rookColumn]!=null){
                    return false;
                }
                rookColumn+=columnIncrease;
            }
            return true;
        }
        else if(rookColumn==kingColumn){
            rookRow+=rowIncrease;
            while(rookRow!=kingRow){
                if(GamePart.elements[rookRow][rookColumn]!=null){
                    return false;
                }
                rookRow+=rowIncrease;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        if(super.getRow()==selectedRow){
            int columnStart=super.getColumn();
            int increase=1;

            if(columnStart>selectedColumn){
                increase=-1;
            }
            columnStart+=increase;

            while(columnStart!=selectedColumn){
                if(GamePart.elements[selectedRow][columnStart]!=null){
                    return false;
                }
                columnStart+=increase;
            }
        }
        else{
            int rowStart=super.getRow();
            int increase=1;

            if(rowStart>selectedRow){
                increase=-1;
            }
            rowStart+=increase;

            while(rowStart!=selectedRow){
                if(GamePart.elements[rowStart][selectedColumn]!=null){
                    return false;
                }
                rowStart+=increase;
            }
        }
        return true;
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        int rookRow=super.getRow();
        int rookColumn=super.getColumn();
        int rowIncrease=1,columnIncrease=1;

        if(rookRow>kingRow){
            rowIncrease=-1;
        }
        if(rookColumn>kingColumn){
            columnIncrease=-1;
        }

        boolean checkMate;
        if(rookRow==kingRow){
            while(rookColumn!=kingColumn){
                checkMate=rules.checkBishopsAvoidMate(rookRow,rookColumn,false) |
                        rules.checkKnightAvoidMate(rookRow,rookColumn) | rules.checkRookAvoidMate(rookRow,rookColumn,false) |
                        rules.checkQueenAvoidMate(rookRow,rookColumn) | rules.checkKingAvoidMate() |
                        rules.checkPawnsAvoidMate(rookRow,rookColumn);

                if(checkMate){
                    return true;
                }
                rookColumn+=columnIncrease;
            }
        }
        else if(rookColumn==kingColumn){
            while(rookRow!=kingRow){
                checkMate=rules.checkBishopsAvoidMate(rookRow,rookColumn,false) |
                        rules.checkKnightAvoidMate(rookRow,rookColumn) | rules.checkRookAvoidMate(rookRow,rookColumn,false) |
                        rules.checkQueenAvoidMate(rookRow,rookColumn) | rules.checkKingAvoidMate() |
                        rules.checkPawnsAvoidMate(rookRow,rookColumn);

                if(checkMate){
                    return true;
                }
                rookRow+=rowIncrease;
            }
        }

        return false;
    }
}

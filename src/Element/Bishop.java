package Element;

import Game.GamePart;
import static Game.GamePart.*;

import java.awt.*;

public class Bishop extends Elements{

    public Bishop(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        int rowDiff=Math.abs(selectedRow-super.getRow());
        int columnDiff=Math.abs(selectedColumn-super.getColumn());

        if(rowDiff==columnDiff  && rowDiff!=0){
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        int rowIncrease=1,columnIncrease=1;

        int bishopRow=super.getRow();
        int bishopColumn=super.getColumn();

        if(Math.abs(bishopRow-kingRow)==Math.abs(bishopColumn-kingColumn)) {
            if (bishopRow > kingRow) {
                rowIncrease = -1;
            }
            if (bishopColumn > kingColumn) {
                columnIncrease = -1;
            }

            bishopRow+=rowIncrease;
            bishopColumn+=columnIncrease;

            while(bishopRow!=kingRow && bishopColumn!=kingColumn){
                if(elements[bishopRow][bishopColumn]!=null){
                    return false;
                }
                bishopRow+=rowIncrease;
                bishopColumn+=columnIncrease;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        int rowStart=super.getRow();
        int columnStart=super.getColumn();
        int rowIncrease=1,columnIncrease=1;

        if(rowStart>selectedRow){
            rowIncrease=-1;
        }
        if(columnStart>selectedColumn){
            columnIncrease=-1;
        }

        rowStart+=rowIncrease;
        columnStart+=columnIncrease;

        while (rowStart!=selectedRow && columnStart!=selectedColumn){
            if(elements[rowStart][columnStart]==null){
                rowStart+=rowIncrease;
                columnStart+=columnIncrease;
            }
            else{
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        int bishopRow=super.getRow();
        int bishopColumn=super.getColumn();
        int rowIncrease=1,columnIncrease=1;

        if(bishopRow>kingRow){
            rowIncrease=-1;
        }

        if(bishopColumn>kingColumn){
            columnIncrease=-1;
        }

        boolean check;
        while (bishopRow != kingRow && bishopColumn != kingColumn) {
            check=rules.checkBishopsAvoidMate(bishopRow,bishopColumn,false) |
                    rules.checkKnightAvoidMate(bishopRow,bishopColumn) | rules.checkRookAvoidMate(bishopRow,bishopColumn,false) |
                    rules.checkQueenAvoidMate(bishopRow,bishopColumn) | rules.checkKingAvoidMate() |
                    rules.checkPawnsAvoidMate(bishopRow,bishopColumn);

            if(check){
                return true;
            }

            bishopRow+=rowIncrease;
            bishopColumn+=columnIncrease;
        }

        return false;
    }
}

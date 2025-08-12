package Game;

import Element.ElementName;
import Element.Elements;

import java.awt.*;
import java.util.ArrayList;

import static Game.GamePart.elements;
import static Element.ElementName.*;

public class GameRules {
    private final Color playerColor;
    private final ArrayList<Elements> elementsCheck=new ArrayList<>();

    public GameRules(Color playerColor){
        this.playerColor=playerColor;
    }

    private Elements getKing(){
        for(Elements[] el: elements){
            for(Elements e:el){
                if(e!=null) {
                    if (e.getName()==king && e.getColor()==playerColor) {
                        return e;
                    }
                }
            }
        }
        return null;
    }

    public boolean checkMove(Elements element,int selectedRow,int selectedColumn){
        if(playerColor==Color.white){
            if(element.getName()==pawn){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==knight){
                return element.allowedCells(selectedRow,selectedColumn);
            }

            else if(element.getName()==bishop){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==queen){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==king){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else{
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }
        }

        else{
            if(element.getName()==pawn){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==knight){
                return element.allowedCells(selectedRow,selectedColumn);
            }

            else if(element.getName()==bishop){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==queen){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else if(element.getName()==king){
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }

            else{
                if(element.allowedCells(selectedRow,selectedColumn)){
                    return element.blankCheck(selectedRow,selectedColumn);
                }
                else return false;
            }
        }
    }

    public boolean kingCheck(boolean add){
        Elements king=getKing();
        boolean check=false;

        for(Elements[] el: elements){
            for(Elements e:el){
                if(e!=null && e.getColor()!=playerColor){
                    boolean temp=e.kingCheck(king.getRow(),king.getColumn());
                    if(temp && add){
                        elementsCheck.add(e);
                    }
                    check|=temp;
                }
            }
        }

        return check;
    }

    private boolean checkMate(){
        Elements king=getKing();
        boolean check=false;
        if(elementsCheck.size()==1) {
            check = elementsCheck.get(0).checkMate(king.getRow(),king.getColumn());
        }
        else{
            check=checkKingAvoidMate();
        }
        elementsCheck.clear();
        return check;
    }

    public boolean checkBishopsAvoidMate(int row, int column, boolean queen){
        int rowCounter,columnCounter;
        int rowIncrease,columnIncrease;

        ArrayList<Elements> bishops;
        if(!queen){
            bishops=getElements(bishop);
        }
        else{
            bishops=getElements(ElementName.queen);
        }

        for(Elements el:bishops){
            boolean check=true;

            if(el.allowedCells(row,column)){
                rowCounter=el.getRow();
                columnCounter=el.getColumn();
                rowIncrease=1;
                columnIncrease=1;

                if(rowCounter>row){
                    rowIncrease=-1;
                }
                if(columnCounter>column){
                    columnIncrease=-1;
                }
                rowCounter+=rowIncrease;
                columnCounter+=columnIncrease;

                while(rowCounter!=row && columnCounter!=column){
                    if (elements[rowCounter][columnCounter] != null) {
                        check = false;
                        break;
                    }
                    rowCounter+=rowIncrease;
                    columnCounter+=columnIncrease;
                }
                if(check) {
                    int tempRow=el.getRow();
                    int tempColumn=el.getColumn();

                    Elements tempElement= elements[row][column];
                    elements[row][column]=el;
                    elements[tempRow][tempColumn]=null;
                    el.setRow(row);
                    el.setColumn(column);

                    boolean checkAfterChange=kingCheck(false);

                    elements[row][column]=tempElement;
                    elements[tempRow][tempColumn]=el;
                    el.setRow(tempRow);
                    el.setColumn(tempColumn);

                    if(!checkAfterChange) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean checkKnightAvoidMate(int row, int column){
        ArrayList<Elements> knights=getElements(ElementName.knight);
        for(Elements el:knights){
            if(el.allowedCells(row,column)){
                int tempRow=el.getRow();
                int tempColumn=el.getColumn();

                Elements tempElement=elements[row][column];
                elements[row][column]=el;
                elements[tempRow][tempColumn]=null;
                el.setRow(row);
                el.setColumn(column);

                boolean checkAfterChange=kingCheck(false);

                elements[row][column]=tempElement;
                elements[tempRow][tempColumn]=el;
                el.setRow(tempRow);
                el.setColumn(tempColumn);

                if(!checkAfterChange) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkRookAvoidMate(int row, int column, boolean queen){
        int rowCounter,columnCounter;
        int rowIncrease,columnIncrease;

        ArrayList<Elements> rooks;
        if(!queen){
            rooks=getElements(rook);
        }
        else{
            rooks=getElements(ElementName.queen);
        }

        for(Elements el:rooks){
            boolean check=true;
            rowCounter=el.getRow();
            columnCounter=el.getColumn();
            rowIncrease=1;
            columnIncrease=1;

            if(rowCounter==row){
                if(columnCounter>column){
                    columnIncrease=-1;
                }

                columnCounter+=columnIncrease;
                while (columnCounter!=column){
                    if(elements[rowCounter][columnCounter]!=null){
                        check=false;
                        break;
                    }
                    columnCounter+=columnIncrease;
                }
                if(check){
                    int tempRow=el.getRow();
                    int tempColumn=el.getColumn();

                    Elements tempElement=elements[row][column];
                    elements[row][column]=el;
                    elements[tempRow][tempColumn]=null;
                    el.setRow(row);
                    el.setColumn(column);

                    boolean checkAfterChange=kingCheck(false);

                    elements[row][column]=tempElement;
                    elements[tempRow][tempColumn]=el;
                    el.setRow(tempRow);
                    el.setColumn(tempColumn);

                    if(!checkAfterChange) {
                        return true;
                    }
                }
            }
            else if(columnCounter==column){
                if(rowCounter>row){
                    rowIncrease=-1;
                }

                rowCounter+=rowIncrease;
                while (rowCounter!=row){
                    if(elements[rowCounter][columnCounter]!=null){
                        check=false;
                        break;
                    }
                    rowCounter+=rowIncrease;
                }
                if(check){
                    int tempRow=el.getRow();
                    int tempColumn=el.getColumn();

                    Elements tempElement=elements[row][column];
                    elements[row][column]=el;
                    elements[tempRow][tempColumn]=null;
                    el.setRow(row);
                    el.setColumn(column);

                    boolean checkAfterChange=kingCheck(false);

                    elements[row][column]=tempElement;
                    elements[tempRow][tempColumn]=el;
                    el.setRow(tempRow);
                    el.setColumn(tempColumn);

                    if(!checkAfterChange) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean checkQueenAvoidMate(int row,int column){
        boolean crossCheck = checkBishopsAvoidMate(row, column, true);
        boolean rowColumnCheck = checkRookAvoidMate(row, column, true);
        return crossCheck | rowColumnCheck;
    }

    public boolean checkKingAvoidMate(){
        Elements king=getKing();
        int row=king.getRow();
        int column=king.getColumn();
        boolean check;

        if(row>0){
            if(elements[row-1][column]==null){
                elements[row-1][column]=king;
                elements[row][column]=null;
                king.setRow(row-1);

                check=kingCheck(false);

                elements[row][column]=king;
                elements[row-1][column]=null;
                king.setRow(row);

                if(!check){
                    return true;
                }
            }

            if(column>0){
                if(elements[row-1][column-1]==null){
                    elements[row-1][column-1]=king;
                    elements[row][column]=null;
                    king.setRow(row-1);
                    king.setColumn(column-1);

                    check=kingCheck(false);

                    elements[row][column]=king;
                    elements[row-1][column-1]=null;
                    king.setRow(row);
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }

            if(column<7){
                if(elements[row-1][column+1]==null){
                    elements[row-1][column+1]=king;
                    elements[row][column]=null;
                    king.setRow(row-1);
                    king.setColumn(column+1);

                    check=kingCheck(false);

                    elements[row][column]=king;
                    elements[row-1][column+1]=null;
                    king.setRow(row);
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }
        }

        if(row<7){
            if(elements[row+1][column]==null){
                elements[row+1][column]=king;
                elements[row][column]=null;
                king.setRow(row+1);

                check=kingCheck(false);

                elements[row][column]=king;
                elements[row+1][column]=null;
                king.setRow(row);

                if(!check){
                    return true;
                }
            }

            if(column>0) {
                if (elements[row+1][column - 1] == null) {
                    elements[row+1][column - 1] = king;
                    elements[row][column] = null;
                    king.setRow(row+1);
                    king.setColumn(column-1);

                    check=kingCheck(false);

                    elements[row][column] = king;
                    elements[row+1][column - 1] = null;
                    king.setRow(row);
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }

            if(column<7) {
                if (elements[row+1][column+1] == null) {
                    elements[row+1][column+1] = king;
                    elements[row][column] = null;
                    king.setRow(row+1);
                    king.setColumn(column+1);

                    check=kingCheck(false);

                    elements[row][column] = king;
                    elements[row+1][column+1] = null;
                    king.setRow(row);
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }
        }

        if(row==0 || row==7){
            if(column<7) {
                if (elements[row][column + 1] == null) {
                    elements[row][column + 1] = king;
                    elements[row][column] = null;
                    king.setColumn(column+1);

                    check=kingCheck(false);

                    elements[row][column] = king;
                    elements[row][column + 1] = null;
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }

            if(column>0){
                if(elements[row][column-1]==null){
                    elements[row][column-1]=king;
                    elements[row][column]=null;
                    king.setColumn(column-1);

                    check=kingCheck(false);

                    elements[row][column]=king;
                    elements[row][column-1]=null;
                    king.setColumn(column);

                    if(!check){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean checkPawnsAvoidMate(int row, int column){
        int pawnRow,pawnColumn;
        boolean check=false;

        ArrayList<Elements> pawns=getElements(pawn);
        for(Elements el:pawns){
            pawnRow=el.getRow();
            pawnColumn=el.getColumn();

            if(row==pawnRow-2 && column==pawnColumn){
                if(el.getFirstMove()){
                    if(elements[pawnRow-1][column]==null && elements[pawnRow-2][column]==null){
                        check=true;
                    }
                }
            }
            else if(row==pawnRow-1 && (column==pawnColumn-1 || column==pawnColumn+1)){
                Elements value=elements[row][column];
                if(value!=null && !checkCellChosen(value)){
                    check=true;
                }
            }
            else if(row==pawnRow-1 && column==pawnColumn){
                if(elements[row][column]==null){
                    check=true;
                }
            }

            if(check){
                Elements temp=elements[row][column];
                elements[row][column]=el;
                elements[pawnRow][pawnColumn]=null;
                el.setRow(row);
                el.setColumn(column);

                boolean checkAfterChange=kingCheck(false);

                elements[row][column]=temp;
                elements[pawnRow][pawnColumn]=el;
                el.setRow(pawnRow);
                el.setColumn(pawnColumn);

                if(!checkAfterChange) {
                    return true;
                }
                check=false;
            }
        }

        return false;
    }

    private boolean checkCellChosen(Elements value){
        if((value.getName()==pawn || value.getName()==knight || value.getName()==bishop || value.getName()==queen ||
                value.getName()==king || value.getName()==rook) && value.getColor()!=playerColor){

            return playerColor==Color.white;
        }
        else return playerColor==Color.black;
    }

    private ArrayList<Elements> getElements(ElementName value){
        ArrayList<Elements> temp=new ArrayList<>();

        for(Elements[] el : elements){
            for(Elements e:el){
                if(e!=null){
                    if(e.getName()==value && e.getColor()!=playerColor){
                        temp.add(e);
                    }
                }
            }
        }

        return temp;
    }
}

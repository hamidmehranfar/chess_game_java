package Element;

import Game.GamePart;
import static Element.ElementName.*;

import java.awt.*;

public class King extends Elements{

    public King(ElementName name, Color color, int row, int column) {
        super(name, color, row, column);
    }

    @Override
    public boolean allowedCells(int selectedRow, int selectedColumn) {
        int rowDiff=Math.abs(selectedRow-super.getRow());
        int columnDiff=Math.abs(selectedColumn-super.getColumn());

        if((rowDiff==0 || rowDiff==1) && (columnDiff==0 || columnDiff==1)){
            if(super.getFirstMove()){
                setFirstMoveValue();
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean kingCheck(int kingRow, int kingColumn) {
        return false;
    }

    @Override
    public boolean blankCheck(int selectedRow, int selectedColumn) {
        Elements temp;

        if(super.getColumn()+1==selectedColumn){
            if(super.getRow()+1==selectedRow){
                if(selectedColumn!=7){
                    temp= GamePart.elements[selectedRow][selectedColumn+1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow-1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=7){
                        temp=GamePart.elements[selectedRow+1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }

                if(selectedRow!=7){
                    temp=GamePart.elements[selectedRow+1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }

            else if(super.getRow()-1==selectedRow){
                if(selectedColumn!=7){
                    temp=GamePart.elements[selectedRow][selectedColumn+1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow+1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=0){
                        temp=GamePart.elements[selectedRow-1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }

                if(selectedRow!=0){
                    temp=GamePart.elements[selectedRow-1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }

            else if(super.getRow()==selectedRow){
                if(selectedColumn!=7){
                    temp=GamePart.elements[selectedRow][selectedColumn+1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    if(selectedRow!=0){
                        temp=GamePart.elements[selectedRow-1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=7){
                        temp=GamePart.elements[selectedRow+1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }
        }

        else if(super.getColumn()-1==selectedColumn){
            if(super.getRow()+1==selectedRow){
                if(selectedColumn!=0){
                    temp=GamePart.elements[selectedRow][selectedColumn-1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=7){
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }

                if(selectedRow!=7){
                    temp=GamePart.elements[selectedRow+1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }

            else if(super.getRow()-1==selectedRow){
                if(selectedColumn!=0){
                    temp=GamePart.elements[selectedRow][selectedColumn-1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=0){
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }

                if(selectedRow!=0){
                    temp=GamePart.elements[selectedRow-1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    else{
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }

            else if(super.getRow()==selectedRow){
                if(selectedColumn!=0){
                    temp=GamePart.elements[selectedRow][selectedColumn-1];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    if(selectedRow!=0){
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedRow!=7){
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }
        }

        else if(super.getColumn()==selectedColumn){
            if(super.getRow()+1==selectedRow){
                if(selectedRow!=7){
                    temp=GamePart.elements[selectedRow+1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    if(selectedColumn!=7){
                        temp=GamePart.elements[selectedRow+1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedColumn!=0){
                        temp=GamePart.elements[selectedRow+1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }

            else if(super.getRow()-1==selectedRow){
                if(selectedRow!=0){
                    temp=GamePart.elements[selectedRow-1][selectedColumn];
                    if(temp!=null && temp.getName()==king){
                        return false;
                    }

                    if(selectedColumn!=7){
                        temp=GamePart.elements[selectedRow-1][selectedColumn+1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }

                    if(selectedColumn!=0){
                        temp=GamePart.elements[selectedRow-1][selectedColumn-1];
                        if(temp!=null && temp.getName()==king){
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

    @Override
    public boolean checkMate(int kingRow, int kingColumn) {
        return false;
    }
}

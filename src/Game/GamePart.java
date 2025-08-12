package Game;

import Element.*;

import javax.swing.*;
import java.awt.*;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

import static Element.ElementName.*;

public class GamePart extends JFrame {
    private final Icon blackPawnIcon=new ImageIcon("Chess_Pictures\\Black_Pawn.png");
    private final Icon blackKnightIcon=new ImageIcon("Chess_Pictures\\Black_Knight.png");
    private final Icon blackBishopIcon=new ImageIcon("Chess_Pictures\\Black_Bishop.png");
    private final Icon blackRookIcon=new ImageIcon("Chess_Pictures\\Black_Rook.png");
    private final Icon blackQueenIcon=new ImageIcon("Chess_Pictures\\Black_Queen.png");
    private final Icon blackKingIcon=new ImageIcon("Chess_Pictures\\Black_King.png");

    private final Icon whitePawnIcon=new ImageIcon("Chess_Pictures\\White_Pawn.png");
    private final Icon whiteKnightIcon=new ImageIcon("Chess_Pictures\\White_Knight.png");
    private final Icon whiteBishopIcon=new ImageIcon("Chess_Pictures\\White_Bishop.png");
    private final Icon whiteRookIcon=new ImageIcon("Chess_Pictures\\White_Rook.png");
    private final Icon whiteQueenIcon=new ImageIcon("Chess_Pictures\\White_Queen.png");
    private final Icon whiteKingIcon=new ImageIcon("Chess_Pictures\\White_King.png");

    public static final Elements[][] elements=new Elements[8][8];
    private final JButton[][] buttons=new JButton[8][8];
    private JButton selectedButton;

    private final Color playerColor;
    private boolean kingCheck;

    private boolean isSelected=false;
    private boolean castleCheck=false;
    private boolean castleFinish=false;

    private boolean pawnChange=false;
    private Elements elementChange;

    private int selectedRow;
    private int selectedColumn;
    private int elementSelectedRow;
    private int elementSelectedColumn;
    public static GameRules rules;

    private final JLabel turn=new JLabel();
    private final JLabel lblTimer=new JLabel("10:00");
    private int minute=10;
    private int second=0;
    private final Color brown=new Color(185,122,87);

    private boolean playingTurn=true;
    private final Object playerMoveCheck=new Object();

    private Socket socket;
    private final DataOutputStream out;
    private final DataInputStream in;

    public GamePart(Color playerColor) throws IOException {
        this.playerColor=playerColor;
        rules=new GameRules(playerColor);

        setSocketValues();
        out=new DataOutputStream(socket.getOutputStream());
        in=new DataInputStream(socket.getInputStream());

        this.setTitle("Test");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(810,830);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        this.setLayout(null);

        GridLayout layout=new GridLayout(8,8);
        Panel panel=new Panel(layout);
        panel.setBounds(0,20,800,800);
        turn.setBounds(0,0,100,20);
        lblTimer.setBounds(300,0,100,20);

        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                JButton tempButton=new JButton();
                tempButton.addActionListener(e->{
                    selectedButton=tempButton;
                    if(playingTurn) {
                        setSelectedValues();
                        Elements blankCheck=elements[selectedRow][selectedColumn];

                        if (!isSelected) {
                            if (blankCheck!=null && checkCellChosen(blankCheck)) {
                                isSelected = true;
                                elementSelectedRow = selectedRow;
                                elementSelectedColumn = selectedColumn;
                            }
                        }
                        else {
                            Elements selected = getElement();
                            boolean check = checkMove(selected);

                            if (check) {
                                if (blankCheck==null || !checkCellChosen(blankCheck)) {
                                    selected.setRow(selectedRow);
                                    selected.setColumn(selectedColumn);

                                    Elements temp = elements[selectedRow][selectedColumn];
                                    elements[elementSelectedRow][elementSelectedColumn] = null;
                                    elements[selectedRow][selectedColumn] = selected;

                                    kingCheck=rules.kingCheck(true);

                                    if (!kingCheck) {
                                        synchronized (playerMoveCheck) {
                                            if (selected.getName()==pawn && selectedRow == 0) {
                                                boolean checkValue = setPawnValue();
                                                if (!checkValue) {
                                                    selected.setRow(elementSelectedRow);
                                                    selected.setColumn(elementSelectedColumn);
                                                    elements[elementSelectedRow][elementSelectedColumn] = selected;
                                                    elements[selectedRow][selectedColumn] = temp;
                                                }
                                            else playerMoveCheck.notify();
                                            }
                                            else if (temp == null || temp.getName()!=king) {
                                                Icon tempIcon=buttons[elementSelectedRow][elementSelectedColumn].getIcon();
                                                buttons[elementSelectedRow][elementSelectedColumn].setIcon(null);
                                                buttons[selectedRow][selectedColumn].setIcon(tempIcon);
                                                selected.setRow(selectedRow);
                                                selected.setColumn(selectedColumn);

                                                if (castleCheck) {
                                                    Elements rookElement;
                                                    if (selectedColumn > elementSelectedColumn) {
                                                        buttons[selected.getRow()][selected.getColumn()-1].setIcon(checkRookName());
                                                        elements[selected.getRow()][selected.getColumn() - 1] = elements[7][7];
                                                        rookElement = elements[7][7];
                                                        rookElement.setColumn(selected.getColumn() - 1);
                                                        elements[7][7] = null;
                                                        buttons[selected.getRow()][7].setIcon(null);
                                                    }
                                                    else {
                                                        buttons[selected.getRow()][selected.getColumn()+1].setIcon(checkRookName());
                                                        elements[selected.getRow()][selected.getColumn() + 1] = elements[7][0];
                                                        rookElement = elements[7][0];
                                                        rookElement.setColumn(selected.getColumn() + 1);
                                                        elements[7][0] = null;
                                                        buttons[selected.getRow()][0].setIcon(null);
                                                    }
                                                    rookElement.setRow(selected.getRow());

                                                    castleFinish = true;
                                                    castleCheck = false;
                                                }
                                            playerMoveCheck.notify();
                                            }
                                            else {
                                                selected.setRow(elementSelectedRow);
                                                selected.setColumn(elementSelectedColumn);
                                                elements[elementSelectedRow][elementSelectedColumn] = selected;
                                                elements[selectedRow][selectedColumn] = temp;
                                            }
                                        }
                                    }
                                    else {
                                        selected.setRow(elementSelectedRow);
                                        selected.setColumn(elementSelectedColumn);
                                        elements[elementSelectedRow][elementSelectedColumn] = selected;
                                        elements[selectedRow][selectedColumn] = temp;
                                    }
                                }
                            }
                            isSelected = false;
                        }
                    }
                });

                if((i+j)%2==0){
                    tempButton.setBackground(brown);
                }
                else{
                    tempButton.setBackground(Color.white);
                }
                panel.add(tempButton);
                buttons[i][j]=tempButton;
            }
        }

        Thread playing=new Thread(() -> {
            while(true) {
                synchronized (playerMoveCheck) {
                    try {
                        if (playerColor==Color.white) {
                            playingTurn=true;
                            turn.setText("true");
                            playerMoveCheck.wait();
                            writeSocket();
                            playingTurn=false;
                            turn.setText("false");
                            readSocket();
                        }
                        else {
                            playingTurn=false;
                            turn.setText("false");
                            readSocket();
                            playingTurn=true;
                            turn.setText("true");
                            playerMoveCheck.wait();
                            writeSocket();
                        }
                    }
                    catch (InterruptedException | IOException ignore) {}
                }
            }
        });

        playing.start();

        Timer timer=new Timer(1000,e->{
            if(playingTurn) {
                if (second == 0) {
                    minute--;
                    second = 59;
                    lblTimer.setText(minute + ":" + second);
                }
                else if (second == 1) {
                    second--;
                    lblTimer.setText(minute + ":00");
                }
                else {
                    second--;
                    lblTimer.setText(minute + ":" + second);
                }
            }
        });
        timer.start();

        setValues();

        this.add(turn);
        this.add(lblTimer);
        this.add(panel);
        this.setVisible(true);
    }

    private void readSocket() throws IOException {
        String[] values=in.readUTF().split("-");

        boolean pawnChangeCheck=Boolean.parseBoolean(values[0]);
        int readElementSelectedRow=7-Integer.parseInt(values[1]);
        int readElementSelectedColumn=Integer.parseInt(values[2]);
        int readSelectedRow=7-Integer.parseInt(values[3]);
        int readSelectedColumn=Integer.parseInt(values[4]);
        boolean castle=Boolean.parseBoolean(values[5]);

        if(!pawnChangeCheck) {
            Elements element = elements[readElementSelectedRow][readElementSelectedColumn];
            elements[readElementSelectedRow][readElementSelectedColumn] = null;
            elements[readSelectedRow][readSelectedColumn] = element;

            element.setRow(readSelectedRow);
            element.setColumn(readSelectedColumn);

            Icon tempIcon=buttons[readElementSelectedRow][readElementSelectedColumn].getIcon();
            buttons[readElementSelectedRow][readElementSelectedColumn].setIcon(null);
            buttons[readSelectedRow][readSelectedColumn].setIcon(tempIcon);
        }
        else{
            String tempName=values[6];
            ElementName name=getElementName(tempName);

            Color color=Color.white;
            if(playerColor==Color.white){
                color=Color.black;
            }
            Icon tempIcon=readChangeIcon(name);

            Elements temp=readElement(name,color,readSelectedRow,readSelectedColumn);
            elements[readElementSelectedRow][readElementSelectedColumn] = null;
            elements[readSelectedRow][readSelectedColumn] = temp;

            buttons[readElementSelectedRow][readElementSelectedColumn].setIcon(null);
            buttons[readSelectedRow][readSelectedColumn].setIcon(tempIcon);
        }

        if(castle){
            Icon tempIcon=readChangeIcon(rook);
            Elements rookElement;
            if (readSelectedColumn > readElementSelectedColumn) {
                buttons[readSelectedRow][readSelectedColumn-1].setIcon(tempIcon);
                elements[readSelectedRow][readSelectedColumn-1] = elements[0][7];
                rookElement=elements[0][7];
                rookElement.setColumn(readSelectedColumn-1);
                elements[0][7] = null;
                buttons[0][7].setIcon(null);
            }
            else {
                buttons[readSelectedRow][readSelectedColumn+1].setIcon(tempIcon);
                elements[readSelectedRow][readSelectedColumn + 1] = elements[0][0];
                rookElement=elements[0][0];
                rookElement.setColumn(readSelectedColumn+1);
                elements[0][0] = null;
                buttons[0][0].setIcon(null);
            }
            rookElement.setRow(readSelectedRow);
        }
    }

    private void writeSocket() throws IOException {
        String values=pawnChange+"-"+elementSelectedRow+"-"+elementSelectedColumn+"-"+selectedRow+"-"+selectedColumn+"-"+castleFinish;

        if(pawnChange){
            values+="-"+elementChange.getName();
            pawnChange=false;
        }

        if(castleFinish){
            castleFinish=false;
        }
        out.writeUTF(values);
        out.flush();
    }

    private void setSocketValues() throws IOException {
        if(playerColor==Color.black){
            ServerSocket serverSocket=new ServerSocket(4444);
            socket=serverSocket.accept();
            playingTurn=false;
            turn.setText("false");
        }
        else{
            socket=new Socket("localhost",4444);
            playingTurn=true;
            turn.setText("true");
        }
    }

    private Icon readChangeIcon(ElementName name){
        Icon icon;
        if(playerColor==Color.white){
            switch (name){
                case rook -> icon=blackRookIcon;
                case queen -> icon=blackQueenIcon;
                case bishop -> icon=blackBishopIcon;
                default -> icon=blackKnightIcon;
            }
        }
        else{
            switch (name){
                case rook -> icon=whiteRookIcon;
                case queen -> icon=whiteQueenIcon;
                case bishop -> icon=whiteBishopIcon;
                default -> icon=whiteKnightIcon;
            }
        }
        return icon;
    }

    private void setSelectedValues(){
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                if(buttons[i][j]==selectedButton){
                    selectedRow=i;
                    selectedColumn=j;
                    return;
                }
            }
        }
    }

    private ElementName getElementName(String name){
        if(name.equals("rook")){
            return rook;
        }
        else if(name.equals("bishop")){
            return bishop;
        }
        else if(name.equals("queen")){
            return queen;
        }
        else if(name.equals("pawn")){
            return pawn;
        }
        else if(name.equals("king")){
            return king;
        }
        else{
            return knight;
        }
    }

    private Elements readElement(ElementName name,Color color,int row,int column){
        if(name==queen){
            return new Queen(name,color,row,column);
        }
        else if(name==rook){
            return new Rook(name,color,row,column);
        }
        else if(name==bishop){
            return new Bishop(name,color,row,column);
        }
        else if(name==knight){
            return new Knight(name,color,row,column);
        }
        else{
            return new Pawn(name,color,row,column);
        }
    }

    private void showEl(){
        for(Elements[] el:elements){
            for(Elements e:el){
                if(e==null){
                    System.out.printf("%20s","null");
                }
                else{
                    System.out.printf("%20s",e.getName());
                }
            }
            System.out.println();
        }
    }

    private int getWhiteColorIndex(){
        if(playerColor==Color.white){
            return 7;
        }
        return 0;
    }

    private int getBlackColorIndex(){
        if(playerColor==Color.black){
            return 7;
        }
        return 0;
    }

    private void setValues(){
        int columnCounter=0;
        int rowCounter=getWhiteColorIndex();

        elements[rowCounter][columnCounter]=new Rook(rook,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteRookIcon);

        elements[rowCounter][columnCounter]=new Knight(knight,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteKnightIcon);

        elements[rowCounter][columnCounter]=new Bishop(bishop,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteBishopIcon);

        elements[rowCounter][columnCounter]=new Queen(queen,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteQueenIcon);

        elements[rowCounter][columnCounter]=new King(king,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteKingIcon);

        elements[rowCounter][columnCounter]=new Bishop(bishop,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteBishopIcon);

        elements[rowCounter][columnCounter]=new Knight(knight,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(whiteKnightIcon);

        elements[rowCounter][columnCounter]=new Rook(rook,Color.white,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter].setIcon(whiteRookIcon);

        if(rowCounter==7){
            rowCounter-=1;
        }
        else{
            rowCounter+=1;
        }

        for(int i=0;i<8;i++){
            elements[rowCounter][i]=new Pawn(pawn,Color.white,rowCounter,i);
            buttons[rowCounter][i].setIcon(whitePawnIcon);
        }

        columnCounter=0;
        rowCounter=getBlackColorIndex();

        elements[rowCounter][columnCounter]=new Rook(rook,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackRookIcon);

        elements[rowCounter][columnCounter]=new Knight(knight,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackKnightIcon);

        elements[rowCounter][columnCounter]=new Bishop(bishop,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackBishopIcon);

        elements[rowCounter][columnCounter]=new Queen(queen,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackQueenIcon);

        elements[rowCounter][columnCounter]=new King(king,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackKingIcon);

        elements[rowCounter][columnCounter]=new Bishop(bishop,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackBishopIcon);

        elements[rowCounter][columnCounter]=new Knight(knight,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter++].setIcon(blackKnightIcon);

        elements[rowCounter][columnCounter]=new Rook(rook,Color.black,rowCounter,columnCounter);
        buttons[rowCounter][columnCounter].setIcon(blackRookIcon);

        if(rowCounter==7){
            rowCounter-=1;
        }
        else{
            rowCounter+=1;
        }

        for(int i=0;i<8;i++){
            elements[rowCounter][i]=new Pawn(pawn,Color.black,rowCounter,i);
            buttons[rowCounter][i].setIcon(blackPawnIcon);
        }
    }

    public Elements getElement(){
        for(Elements[] el:elements){
            for(Elements e:el) {
                if(e!=null) {
                    if (e.getRow() == elementSelectedRow && e.getColumn() == elementSelectedColumn) {
                        return e;
                    }
                }
            }
        }
        return null;
    }

    private boolean checkCellChosen(Elements value){
        if((value.getName()==pawn || value.getName()==knight || value.getName()==bishop || value.getName()==queen ||
                value.getName()==king || value.getName()==rook) && value.getColor()!=playerColor){

            return playerColor==Color.white;
        }
        else return playerColor==Color.black;
    }

    private boolean setPawnValue(){
        String[] values={"Rook","Bishop","Queen","Knight"};
        String answer=(String) JOptionPane.showInputDialog(null,"Choose a element","Elements"
                ,JOptionPane.DEFAULT_OPTION,null,values,null);

        if(answer==null){
            return false;
        }

        ElementName name=null;
        Icon tempIcon=null;

        if (answer.equals(values[0])) {
            name = rook;
            tempIcon=whiteRookIcon;
        }
        else if (answer.equals(values[1])) {
            name = bishop;
            tempIcon=whiteBishopIcon;
        }
        else if (answer.equals(values[2])) {
            name = queen;
            tempIcon=whiteQueenIcon;
        }
        else if (answer.equals(values[3])) {
            name = knight;
            tempIcon=whiteKnightIcon;
        }

        elementChange=readElement(name,playerColor,selectedRow,selectedColumn);
        elements[selectedRow][selectedColumn]=elementChange;

        buttons[selectedRow][selectedColumn].setIcon(tempIcon);
        buttons[elementSelectedRow][elementSelectedColumn].setIcon(null);
        pawnChange=true;
        return true;
    }

    private boolean checkCastle(Elements king) {
        if(king.getFirstMove()){
            if(selectedColumn<king.getColumn()){
                if(elements[7][0]!=null && elements[7][0].getName()==rook &&
                        elements[7][0].getColor()==playerColor && elements[7][0].getFirstMove()){

                    for(int i=1;i<king.getColumn();i++){
                        if(elements[7][i]!=null){
                            return false;
                        }
                    }
                    elements[7][0].setFirstMoveValue();
                    castleCheck=true;
                    return true;
                }
            }
            else{
                if(elements[7][7]!=null && elements[7][7].getName()==rook &&
                        elements[7][0].getColor()==playerColor && elements[7][7].getFirstMove()){

                    for(int i=king.getColumn()+1;i<7;i++){
                        if(elements[7][i]!=null){
                            return false;
                        }
                    }
                    elements[7][7].setFirstMoveValue();
                    castleCheck=true;
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkMove(Elements element){
        if(element.getName()==king && (selectedColumn==elementSelectedColumn+2 || selectedColumn==elementSelectedColumn-2)){
            return checkCastle(element);
        }
        else{
            return rules.checkMove(element,selectedRow,selectedColumn);
        }
    }

    private Icon checkRookName(){
        if(playerColor==Color.white){
            return whiteRookIcon;
        }
        else{
            return blackRookIcon;
        }
    }
}
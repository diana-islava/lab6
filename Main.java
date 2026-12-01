import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI(){
        JFrame frame=new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(950, 750);

        JPanel boardContainerPanel=new JPanel(new GridLayout(9, 9));
        JPanel[][] boardCellArray=new JPanel[9][9];
        for(int row=0;row<9;row++){
            for(int col=0;col<9;col++){
                JPanel boardCell=new JPanel(new GridLayout());
                boolean isWhite=(row+col)%2==0;
                boardCell.setBackground(isWhite ? Color.WHITE:Color.GRAY);
                boardCellArray[row][col]=boardCell;
                boardContainerPanel.add(boardCell);
            }
        }

        ChessController controller= new ChessController();
        ChessEventHandler eventHandler=new ChessEventHandler(controller);

        for(int row=0;row<8;row++){
            boardCellArray[row][0].add(new JLabel(Integer.toString(8-row)));
        }
        String charLabels="ABCDEFGH";
        for(int col=1;col<=8;col++){
            boardCellArray[8][col].add(new JLabel(charLabels.substring(col-1,col)));
        }

        frame.add(boardContainerPanel,BorderLayout.CENTER);

        PieceName [] pieces=PieceName.values();
        JComboBox<PieceName> pieceSelector=new JComboBox<>(pieces);

        JPanel controlPanel=new JPanel();

        controlPanel.add(new JLabel("Piece Type:"));
        controlPanel.add(pieceSelector);

        controlPanel.add(new JLabel("Initial Position (Column,Row):"));
            JTextField initRowCol= new JTextField();
            initRowCol.setPreferredSize(new Dimension(50,25));
        controlPanel.add(initRowCol);

        controlPanel.add(new JLabel("Color:"));
            JTextField color= new JTextField();
            color.setPreferredSize(new Dimension(50,25));
        controlPanel.add(color);

        JButton placePieceButton=new JButton("Place Piece");
        controlPanel.add(placePieceButton);

        frame.add(controlPanel,BorderLayout.SOUTH);

        Figure[][] gameBoard=new Figure[8][8];

        placePieceButton.addActionListener(e ->{
            String[] positions=initRowCol.getText().split(",");
            String colorIn=color.getText().strip();

            String piece=pieceSelector.getSelectedItem().toString();
            PieceName name= PieceName.valueOf(piece);

            if(eventHandler.placeSelectedPiece(name, colorIn, positions[0], positions[1])){
                controller.createPiece(PieceName.valueOf(piece), PieceColor.valueOf(colorIn.toUpperCase()), LocationX.valueOf(positions[0].toUpperCase()), Integer.parseInt(positions[1]));
                //String imgToPlace= getImage(PieceName.valueOf(piece), PieceColor.valueOf(colorIn));
                //placeImage(boardCellArray, Integer.parseInt(positions[1]), LocationX.valueOf(positions[0].toUpperCase()), imgToPlace);
            } else {
                ErrorHandler.showError("At least one of the inputs is incorrect");
            }
        });

        controlPanel.add(new JLabel("Target Position (Column,Row):"));
        JTextField targetColRow= new JTextField();
            targetColRow.setPreferredSize(new Dimension(50,25));
        controlPanel.add(targetColRow);

        JButton movePiece = new JButton("Move Piece");
        controlPanel.add(movePiece);

        frame.setVisible(true);
    }

    private static void placeImage(JPanel[][] boardCellArray, int row, LocationX col, String imagePath){
        boardCellArray[row][col.ordinal()].removeAll();

        ImageIcon icon= new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon=new ImageIcon(scaledImage);

        JLabel pieceLabel=new JLabel(scaledIcon);
        boardCellArray[row][col.ordinal()].add(pieceLabel);
        boardCellArray[row][col.ordinal()].revalidate();
        boardCellArray[row][col.ordinal()].repaint();  
    }

    private static String getImage(PieceName name, PieceColor color){
        String [] whitePieces = {null,"lab6/images/wBishop.png","lab6/images/wKing.png","lab6/images/wKnight.png","lab6/images/wPawn.png","lab6/images/wRook.png","lab6/images/wQueen.png"};
        String [] blackPieces = {null,"lab6/images/bBishop.png","lab6/images/bKing.png","lab6/images/bKnight.png","lab6/images/bPawn.png","lab6/images/bRook.png","lab6/images/bQueen.png"};
        if(color==PieceColor.WHITE){
            return whitePieces[name.ordinal()];
        } else if (color==PieceColor.BLACK){
            return blackPieces[name.ordinal()];
        }
        return "";
    }
}

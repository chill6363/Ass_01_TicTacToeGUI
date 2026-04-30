import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame
{
    JButton quitBtn, clearBtn;
    JPanel mainPnl, buttonPnl, statsPnl, footerPnl, dialogPnl;
    JLabel play1WinLbl, play2WinLbl, tiesLbl, titleLbl;
    JTextField play1WinTf, play2WinTf, tiesTf, moveCount;
    JTextArea resultsTA;
    JScrollPane resultsScroller;
    TicTacToeButton[][] buttonBoard = new TicTacToeButton[3][3];
    //1 for X, -1 for O, 0 for null
    int[][] backBoard = new int[3][3];
    boolean XTurn = true;
    int moveTracker = 0, gameTracker = 0;


    public TicTacToeFrame(){
        setTitle("TicToeTac");
        setSize(1000, 1200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Encapsulating Panel
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        add(mainPnl);

        //Create and populate JButton array
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
            {
                buttonBoard[row][col] = new TicTacToeButton(row, col);
                buttonBoard[row][col].setText("");
                buttonBoard[row][col].setFont(new Font("Serif", Font.BOLD, 40));
            }
        //Create and populate backBoard array for the ints :)
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
            {
                backBoard[row][col] = 0;
            }

        //Create and populate panels
        createStatsPanel();
        createButtonPanel();
        createFooter();
        createDialogPanel();

        //Game loop in here 'cause I suck at this
        toeFramework();

    }

    public void toeFramework()
    {
        //Checking for any pressed buttons
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
            {
                //System.out.println("what");
                buttonBoard[row][col].addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        TicTacToeButton btn = ((TicTacToeButton) e.getSource());
                        int row = btn.getRow();
                        int col = btn.getCol();
                        //Player 1's Turn
                        if(XTurn){
                            //If button is empty, move is valid
                            if(isEmpty(row, col)){
                                btn.setText("X");
                                XTurn = false;
                                backBoard[row][col] = 1;
                                moveCount.setText("" + moveTracker++);
                                if(moveTracker >= 5 && isWin(1)){
                                    hasWon(1);
                                }
                                else if(moveTracker >= 9){
                                    isTie();
                                }
                            }
                            //Give user a popup telling them their move was incorrect
                            else{
                                JOptionPane.showMessageDialog(null, "Please select an empty space", "Invalid Selection", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                        //Player 2's Turn
                        else{
                            if(isEmpty(row, col)){
                                btn.setText("O");
                                XTurn = true;
                                backBoard[row][col] = -1;
                                moveCount.setText("" + moveTracker++);
                                if(moveTracker >= 5 && isWin(-1)){
                                    hasWon(-1);
                                }
                                else if(moveTracker >= 9){
                                    isTie();
                                }
                            }
                            //Idiot misclicked smh
                            else{
                                JOptionPane.showMessageDialog(null, "Please select an empty space", "Invalid Selection", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                });
            }
    }

    public void createStatsPanel()
    {
        //Stats Panel at top
        statsPnl = new JPanel();
        statsPnl.setLayout(new GridLayout(2, 3));
        statsPnl.setBorder(BorderFactory.createTitledBorder("Stats Panel"));

        //Player 1 Label
        play1WinLbl = new JLabel("Player 1");
        play1WinLbl.setFont(new Font("Serif", Font.BOLD, 15));
        play1WinLbl.setHorizontalAlignment(JLabel.CENTER);
        statsPnl.add(play1WinLbl);

        //Title Label
        tiesLbl = new JLabel("Ties");
        tiesLbl.setFont(new Font("Serif", Font.BOLD, 15));
        tiesLbl.setHorizontalAlignment(JLabel.CENTER);
        statsPnl.add(tiesLbl);

        //Player 2 Label
        play2WinLbl = new JLabel("Player 2");
        play2WinLbl.setFont(new Font("Serif", Font.BOLD, 15));
        play2WinLbl.setHorizontalAlignment(JLabel.CENTER);
        statsPnl.add(play2WinLbl);

        //Player 1 Score
        play1WinTf = new JTextField(10);
        play1WinTf.setFont(new Font("Serif", Font.PLAIN, 12));
        play1WinTf.setPreferredSize(new Dimension(50, 50));
        play1WinTf.setHorizontalAlignment(JTextField.CENTER);
        play1WinTf.setEditable(false);
        statsPnl.add(play1WinTf);

        //Total Ties
        tiesTf = new JTextField();
        tiesTf.setFont(new Font("Serif", Font.PLAIN, 12));
        tiesTf.setPreferredSize(new Dimension(50, 50));
        tiesTf.setHorizontalAlignment(JTextField.CENTER);
        tiesTf.setEditable(false);
        statsPnl.add(tiesTf);

        //Player 2 Score
        play2WinTf = new JTextField();
        play2WinTf.setFont(new Font("Serif", Font.PLAIN, 12));
        play2WinTf.setPreferredSize(new Dimension(50, 50));
        play2WinTf.setHorizontalAlignment(JTextField.CENTER);
        play2WinTf.setEditable(false);
        statsPnl.add(play2WinTf);

        //Add it all to the main panel
        mainPnl.add(statsPnl, BorderLayout.NORTH);
        play1WinTf.setText("0");
        play2WinTf.setText("0");
        tiesTf.setText("0");
    }

    public void createButtonPanel()
    {
        buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(3, 3));
        buttonPnl.setBorder(BorderFactory.createTitledBorder("Buttons Panel"));
        //Fill 3x3 GridLayout with a bunch of buttons or something
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
            {
                buttonPnl.add(buttonBoard[row][col]);
            }
        mainPnl.add(buttonPnl, BorderLayout.CENTER);
    }

    public void createFooter()
    {
        //Quit and Clear Game buttons placed on the South side of the GUI
        footerPnl = new JPanel();
        quitBtn = new JButton("Quit");
        clearBtn = new JButton("Clear");
        quitBtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit? Current progress will be lost.", "Quit", JOptionPane.YES_NO_OPTION);
                if(result == JOptionPane.YES_OPTION){
                    System.exit(0);
                }
            }
        });
        clearBtn.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to clear the buttonBoard? Scores will be reset.", "Clear Scores & Board", JOptionPane.YES_NO_OPTION);
                if(result == JOptionPane.YES_OPTION){
                    clearBoard();
                }
            }
        });
        footerPnl.add(clearBtn);
        footerPnl.add(quitBtn);
        mainPnl.add(footerPnl, BorderLayout.SOUTH);
    }

    public void createDialogPanel()
    {
        //Move Counter
        dialogPnl = new JPanel(new BorderLayout());
        moveCount = new JTextField();
        moveCount.setFont(new Font("Serif", Font.BOLD, 16));
        moveCount.setEditable(false);
        moveCount.setBorder(BorderFactory.createTitledBorder("Move Count"));
        moveCount.setHorizontalAlignment(JTextField.CENTER);
        moveCount.setText("0");
        moveCount.setBackground(Color.WHITE);

        //Game Results text area
        resultsTA = new JTextArea();
        resultsTA.setFont(new Font("Serif", Font.PLAIN, 12));
        resultsTA.setEditable(false);
        resultsTA.setBorder(BorderFactory.createTitledBorder("Results"));
        resultsTA.setLineWrap(true);
        resultsTA.setWrapStyleWord(true);
        resultsTA.setBackground(Color.WHITE);

        //moveCount needs to be much smaller than resultsTA
        moveCount.setPreferredSize(new Dimension(225, 80));
        dialogPnl.setPreferredSize(new Dimension(225, 300));

        //East side of GUI
        resultsScroller = new JScrollPane(resultsTA);
        dialogPnl.add(moveCount, BorderLayout.NORTH);
        dialogPnl.add(resultsScroller);
        mainPnl.add(dialogPnl, BorderLayout.EAST);
    }

    public void clearBoard(){
        //Clear board when prompted (Clear button)
        play1WinTf.setText("0");
        play2WinTf.setText("0");
        tiesTf.setText("0");
        moveTracker = 0;
        moveCount.setText(String.valueOf(moveTracker));
        resultsTA.setText("");
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                buttonBoard[row][col].setText("");
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                backBoard[row][col] = 0;
    }

    public boolean isEmpty(int row, int col){
        //Checks if a spot is valid to place a tic or tac
        return backBoard[row][col] == 0;
    }

    public boolean isWin(int player){
        //Returns all possible true wins
        //Horizontals checked first
        return (backBoard[0][0] == player && backBoard[0][0] == backBoard[0][1] && backBoard[0][1] == backBoard[0][2]) ||
                (backBoard[1][0] == player && backBoard[1][0] == backBoard[1][1] && backBoard[1][1] == backBoard[1][2]) ||
                (backBoard[2][0] == player && backBoard[2][0] == backBoard[2][1] && backBoard[2][1] == backBoard[2][2]) ||
                //Verticals
                (backBoard[0][0] == player && backBoard[0][0] == backBoard[1][0] && backBoard[1][0] == backBoard[2][0]) ||
                (backBoard[0][1] == player && backBoard[0][1] == backBoard[1][1] && backBoard[1][1] == backBoard[2][1]) ||
                (backBoard[0][2] == player && backBoard[0][2] == backBoard[1][2] && backBoard[1][2] == backBoard[2][2]) ||
                //Diagonals
                (backBoard[0][0] == player && backBoard[0][0] == backBoard[1][1] && backBoard[1][1] == backBoard[2][2]);

    }

    public void hasWon(int player){
        //Game is concluded and winner is given a point. Players are asked if they want to continue playing.
        gameTracker++;
        if(player == 1){
            int wins = Integer.parseInt(play1WinTf.getText());
            wins++;
            play1WinTf.setText("" + wins);
            resultsTA.append("Game " + gameTracker + ": Player 1 wins! Good job!\n");
            JOptionPane.showMessageDialog(null, "Player 1 wins! Good job!");
        }
        else{
            int wins = Integer.parseInt(play2WinTf.getText());
            wins++;
            play2WinTf.setText("" + wins);
            resultsTA.append("Game " + gameTracker + ": Player 2 wins! Nice job!\n");
            JOptionPane.showMessageDialog(null, "Player 2 wins! Nice job!");
        }
        int result = JOptionPane.showConfirmDialog(null, "Would you like to play again? (No will quit the program!)", "Someone Won!!", JOptionPane.YES_NO_OPTION);
        if(result == JOptionPane.NO_OPTION){
            System.exit(0);
        }
        moveTracker = 0;
        moveCount.setText(String.valueOf(moveTracker));
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                buttonBoard[row][col].setText("");
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                backBoard[row][col] = 0;
    }

    public void isTie(){
        //Game ended in a tie. Nobody wins. Players are asked if they would like to play again.
        gameTracker++;
        int ties = Integer.parseInt(tiesTf.getText());
        ties++;
        tiesTf.setText("" + ties);
        resultsTA.append("Game " + gameTracker + ": Nobody Wins! Nice job!\n");
        JOptionPane.showMessageDialog(null, "Nobody Wins! Nice job!");
        int result = JOptionPane.showConfirmDialog(null, "Would you like to play again? (No will quit the program!)", "Its a tie...", JOptionPane.YES_NO_OPTION);
        if(result == JOptionPane.NO_OPTION){
            System.exit(0);
        }
        moveTracker = 0;
        moveCount.setText(String.valueOf(moveTracker));
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                buttonBoard[row][col].setText("");
        for(int row = 0; row < 3; row++)
            for(int col = 0; col < 3; col++)
                backBoard[row][col] = 0;
    }
}

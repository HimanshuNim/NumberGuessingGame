package pack.game;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class NumberGuessingGame extends JFrame {

    JLabel title;
    JLabel result;
    JLabel attempts;

    JTextField userGuess;

    JButton check;
    JButton newGame;

    int totalAttempts;
    int randomNumber;


    public NumberGuessingGame(){
        setTitle("Number Guessing Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450,350);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);


        //titleLabel
        title=new JLabel("Guess a Number between 1 to 100");
        title.setBounds(25,20,400,40);
        title.setHorizontalAlignment(JLabel.CENTER);
        title.setFont(new Font("Arial",Font.BOLD,20));
        add(title);

        //UserGuess
        userGuess=new JTextField();
        userGuess.setBounds(125,90,200,35);
        userGuess.setHorizontalAlignment(JTextField.CENTER);
        add(userGuess);

        //resultLabel

        result=new JLabel();
        result.setBounds(75,210,300,15);
        result.setFont(new Font("Arial",Font.BOLD,20));
        add(result);

        //attempts

        attempts=new JLabel();
        attempts.setText("Attempts: "+totalAttempts);
        attempts.setBounds(160,250,120,25);
        attempts.setFont(new Font("Arial",Font.BOLD,20));
        add(attempts);


        //checkButton

        check=new JButton("Check");
        check.setBounds(90,150,120,40);
        check.setFocusable(false);

        check.addActionListener(e -> {
            check();
        });
        add(check);


        //new Game button

        newGame=new JButton("New Game");
        newGame.setBounds(240,150,120,40);
        newGame.setFocusable(false);
        newGame.addActionListener(e -> {
            newGame();
        });
        add(newGame);

        newGame();


        setVisible(true);
    }

    void newGame(){
        Random random=new Random();
        randomNumber=random.nextInt(100)+1;
        totalAttempts=10;
        userGuess.setText("");
        attempts.setText("Attempts: "+totalAttempts);
        result.setText("");
        check.setEnabled(true);

    }

    void check(){

        int number;

        try{
            number=Integer.parseInt(userGuess.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,"Please Enter a Valid Number");
            userGuess.setText("");
            return;
        }

        if(number < 1 || number > 100){
            JOptionPane.showMessageDialog(null,"Please Choose a Number Between 1 to 100");
            userGuess.setText("");
            return;
        }

        if(number > randomNumber){
            result.setText("Number is Greater than this!");

        }else if(number < randomNumber){
            result.setText("Number is Smaller than this!");

        }else {
            result.setText("Congratulations! You Win!");
            JOptionPane.showMessageDialog(null,"Win! \n Number was : "+randomNumber);
            check.setEnabled(false);
            return;
        }

        totalAttempts--;
        userGuess.setText("");
        attempts.setText("Attempts: "+totalAttempts);

        if(totalAttempts <= 0){
            JOptionPane.showMessageDialog(null,"You Lose!\nNumber Was: "+randomNumber);
            check.setEnabled(false);
            userGuess.setText("");
        }
    }

}

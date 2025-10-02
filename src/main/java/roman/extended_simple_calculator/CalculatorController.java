package roman.extended_simple_calculator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import javafx.event.ActionEvent;

public class CalculatorController {

    //Input window
    @FXML
    private Label value;

    //Operations
    @FXML
    private Button add;

    @FXML
    private Button sub;

    @FXML
    private Button mul;

    @FXML
    private Button div;

    @FXML
    private Button clean;

    @FXML
    private Button plusMinus;

    @FXML
    private Button onePercent;

    @FXML
    private Button comma;

    private Button previousOperator;

    @FXML
    private CalculatorModel cm = new CalculatorModel();

    //Numbers
    @FXML
    private Button one;

    @FXML
    private Button two;

    @FXML
    private Button three;

    @FXML
    private Button four;

    @FXML
    private Button five;

    @FXML
    private Button six;

    @FXML
    private Button seven;

    @FXML
    private Button eight;

    @FXML
    private Button nine;

    @FXML
    private Button zero;

    @FXML
    private void addNumber(ActionEvent event) {
        if (event.getSource() == one){
            value.setText(value.getText() + "1");
        }
        else if (event.getSource() == two) {
            value.setText(value.getText() + "2");
        }
        else if (event.getSource() == three) {
            value.setText(value.getText() + "3");
        }
        else if (event.getSource() == four) {
            value.setText(value.getText() + "4");
        }
        else if(event.getSource() == five) {
            value.setText(value.getText() + "5");
        }
        else if (event.getSource() == six) {
            value.setText(value.getText() + "6");
        }
        else if (event.getSource() == seven) {
            value.setText(value.getText() + "7");
        }
        else if (event.getSource() == eight) {
            value.setText(value.getText() + "8");
        }
        else if (event.getSource() == nine) {
            value.setText(value.getText() + "9");
        }
        else if (event.getSource() == zero) {
            value.setText(value.getText() + "0");
        }
    }

    @FXML
    private void cleanText(){
        value.setText("");
    }

    @FXML
    private void specificOperation(ActionEvent event) {
        if (event.getSource() == onePercent) {
            value.setText(cm.percentage(value.getText()));
        }
        else {
            value.setText(cm.reversedNumber(value.getText()));
        }
    }

//    @FXML
//    private void plusMinus() {
//        cm.reversedNumber(value.getText());
//    }



    @FXML
    private void handleAction (ActionEvent event){
        String s = value.getText();
        if (event.getSource() == add){
            if (!s.equals("")){
                value.setText(value.getText() + " + ");
                previousOperator = add;
            }
        }
        else if(event.getSource() == sub){
            if (!s.equals("")){
                value.setText(value.getText() + " - ");
                previousOperator = sub;
            }
        }
        else if(event.getSource() == mul){
            if (!s.equals("")){
                value.setText(value.getText() + " * ");
                previousOperator = mul;
            }
        }
        else if (event.getSource() == div) {
            if (!s.equals("")){
                value.setText(value.getText() + " / ");
                previousOperator = div;
            }
        }
    }

    @FXML
    private void putDot(){
        value.setText(value.getText() + ".");
    }

    @FXML
    private void calculate(){
        String result = "";
        String info = value.getText();
        if (previousOperator == add){
            result = String.valueOf(cm.addNumbers(info));
        }
        else if (previousOperator == sub){
            result = String.valueOf(cm.subtractNumbers(info));
        }
        else if (previousOperator == mul) {
            result = String.valueOf(cm.multiplyNumbers(info));
        }
        else if (previousOperator == div) {
            result = String.valueOf(cm.divideNumbers(info));
        }
        value.setText(result);
    }


}

package roman.extended_simple_calculator;

import javafx.fxml.FXML;

import java.util.ArrayList;

public class CalculatorModel {

    public double parsingStrings(String str){
        String res = str;
        if (str.contains("(") || str.contains(")")){
            res = str.replace("(", "").replace(")", "");
        }
        return Double.parseDouble(res);
    }

    public double addNumbers(String row){
        String[] lst = row.split(" \\+ ");
        double a = parsingStrings(lst[0]);
        double b = parsingStrings(lst[1]);
        return a + b;
    }

    public double subtractNumbers(String row){
        String[] lst = row.split(" \\- ");
        double a = parsingStrings(lst[0]);
        double b = parsingStrings(lst[1]);
        return a - b;
    }

    public double multiplyNumbers(String row){
        String[] lst = row.split(" \\* ");
        double a = parsingStrings(lst[0]);
        double b = parsingStrings(lst[1]);
        return a * b;
    }

    public double divideNumbers(String row){
        String[] lst = row.split(" / ");
        double a = parsingStrings(lst[0]);
        double b = parsingStrings(lst[1]);
        return a / b;
    }

    public String percentage(String row){
        String operation = "";
        String[] lst;
        if (row.contains(" + ")){
            operation = " \\+ ";
            lst = row.split(operation);
            double a = parsingStrings(lst[0]);
            double b = parsingStrings(lst[1]);
            double c = (a / 100) * b;
            if (c < 0){
                String last = "(" + c + ")";
                return a + " + " + last;
            }
            return a + " + " + c;
        }
        else if (row.contains(" - ")) {
            operation = " - ";
            lst = row.split(operation);
            double a = parsingStrings(lst[0]);
            double b = parsingStrings(lst[1]);
            double c = (a / 100) * b;
            if (c < 0){
                String last = "(" + c + ")";
                return a + " - " + last;
            }
            return a + " - " + c;
        }
        else if (row.contains(" * ")) {
            operation = " \\* ";
            lst = row.split(operation);
            double a = parsingStrings(lst[0]);
            double b = parsingStrings(lst[1]);
            double c = (a / 100) * b;
            if (c < 0){
                String last = "(" + c + ")";
                return a + " * " + last;
            }
            return a + " * " + c;
        }
        else if (row.contains(" / ")) {
            operation = " / ";
            lst = row.split(operation);
            double a = parsingStrings(lst[0]);
            double b = parsingStrings(lst[1]);
            double c = (a / 100) * b;if (c < 0){
                String last = "(" + c + ")";
                return a + " / " + last;
            }
            return a + " / " + c;
        }
        else {
            double res = Double.parseDouble(row) / 100;
            String s = String.valueOf(res);
            return s;
        }
    }

    public String reversedNumber(String row){
        String operation;
        String[] lst;
        if (row.contains(" + ")){
            operation = " \\+ ";
            lst = row.split(operation);
            double b = (Double.parseDouble(lst[lst.length -1]) * -1);
            return lst[0] + " + " + "(" + String.valueOf(b)+ ")";
        }
        else if (row.contains(" - ")) {
            operation = " - ";
            lst = row.split(operation);
            double b = (Double.parseDouble(lst[lst.length -1]) * -1);
            return lst[0] + " - " + "(" + String.valueOf(b)+ ")";
        }
        else if (row.contains(" * ")) {
            operation = " \\* ";
            lst = row.split(operation);
            double b = (Double.parseDouble(lst[lst.length -1]) * -1);
            return lst[0] + " * " + "(" + String.valueOf(b)+ ")";
        }
        else if (row.contains(" / ")) {
            operation = " / ";
            lst = row.split(operation);
            double b = (Double.parseDouble(lst[lst.length -1]) * -1);
            return lst[0] + " / " + "(" + String.valueOf(b)+ ")";
        }
        else{
            double res = Double.parseDouble(row) * -1;
            return String.valueOf(res);
        }
    }


}

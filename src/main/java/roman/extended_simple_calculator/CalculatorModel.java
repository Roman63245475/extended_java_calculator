package roman.extended_simple_calculator;

public class CalculatorModel {

    public double addNumbers(String row){
        String[] lst = row.split(" \\+ ");
        double a = Double.parseDouble(lst[0]);
        double b = Double.parseDouble(lst[1]);
        return a + b;
    }

    public double subtractNumbers(String row){
        String[] lst = row.split(" \\- ");
        double a = Double.parseDouble(lst[0]);
        double b = Double.parseDouble(lst[1]);
        return a - b;
    }

    public double multiplyNumbers(String row){
        String[] lst = row.split(" \\* ");
        double a = Double.parseDouble(lst[0]);
        double b = Double.parseDouble(lst[1]);
        return a * b;
    }

    public double divideNumbers(String row){
        String[] lst = row.split(" / ");
        double a = Double.parseDouble(lst[0]);
        double b = Double.parseDouble(lst[1]);
        return a / b;
    }
}

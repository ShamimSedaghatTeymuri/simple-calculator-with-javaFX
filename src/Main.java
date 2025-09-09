import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class Main extends Application {

    double num1 = 0;
    String operator = "";

    public void start(Stage primaryStage) {
        primaryStage.setTitle("Calculator");
        GridPane grid = new GridPane();

        TextField display = new TextField();
        display.setEditable(false);

        display.setStyle("-fx-font-size: 24px; -fx-alignment: center-right; -fx-background-color: #dfe69d");

        Button btn0 = new Button("0");
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");
        Button btnDot = new Button(".");
        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("×");
        Button btnDivide = new Button("÷");
        Button btnEquals = new Button("=");
        Button btnClear = new Button("C");

        grid.add(display, 0, 0, 4, 1);

        grid.add(btn7 , 0, 1);
        grid.add(btn8 , 1, 1);
        grid.add(btn9 , 2, 1);
        grid.add(btnDivide , 3, 1);

        grid.add(btn4 , 0, 2);
        grid.add(btn5 , 1, 2);
        grid.add(btn6 , 2, 2);
        grid.add(btnMultiply , 3, 2);

        grid.add(btn1 , 0, 3);
        grid.add(btn2 , 1, 3);
        grid.add(btn3 , 2, 3);
        grid.add(btnSubtract , 3, 3);

        grid.add(btn0 , 0, 4);
        grid.add(btnDot , 1, 4);
        grid.add(btnEquals , 2, 4);
        grid.add(btnAdd , 3, 4);

        grid.add(btnClear , 0, 5, 4, 1);

        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new javafx.geometry.Insets(10));

        setNumberButtonStyle(btn0);
        setNumberButtonStyle(btn1);
        setNumberButtonStyle(btn2);
        setNumberButtonStyle(btn3);
        setNumberButtonStyle(btn4);
        setNumberButtonStyle(btn5);
        setNumberButtonStyle(btn6);
        setNumberButtonStyle(btn7);
        setNumberButtonStyle(btn8);
        setNumberButtonStyle(btn9);

        setButtonStyle(btnDot);
        setButtonStyle(btnAdd);
        setButtonStyle(btnSubtract);
        setButtonStyle(btnEquals);
        setButtonStyle(btnMultiply);
        setButtonStyle(btnDivide);

        btnClear.setPrefSize(420, 100);
        btnClear.setStyle("-fx-font-size: 18px; -fx-background-color: #8081f1");


        Scene scene = new Scene(grid, 430, 630);
        primaryStage.setScene(scene);
        primaryStage.show();

        btn0.setOnAction(e -> display.appendText("0"));
        btn1.setOnAction(e -> display.appendText("1"));
        btn2.setOnAction(e -> display.appendText("2"));
        btn3.setOnAction(e -> display.appendText("3"));
        btn4.setOnAction(e -> display.appendText("4"));
        btn5.setOnAction(e -> display.appendText("5"));
        btn6.setOnAction(e -> display.appendText("6"));
        btn7.setOnAction(e -> display.appendText("7"));
        btn8.setOnAction(e -> display.appendText("8"));
        btn9.setOnAction(e -> display.appendText("9"));

        btnDot.setOnAction(e -> {
            if (!display.getText().contains(".")) {
                display.appendText(".");
            }
        });

        btnAdd.setOnAction(e -> {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = "+";
                display.clear();
            }
        });

        btnSubtract.setOnAction(e -> {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = "-";
                display.clear();
            }
        });

        btnMultiply.setOnAction(e -> {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = "×";
                display.clear();
            }
        });

        btnDivide.setOnAction(e -> {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = "÷";
                display.clear();
            }
        });

        btnClear.setOnAction(e -> {
            display.clear();
            num1 = 0;
            operator = "";
        });

        btnEquals.setOnAction(e -> {
            if (!display.getText().isEmpty()) {
                double num2 = Double.parseDouble(display.getText());
                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "×": result = num1 * num2; break;
                    case "÷":
                        if (num2 != 0) result = num1 / num2;
                        else {
                            display.setText("Error");
                            num1 = 0;
                            operator = "";
                            return;
                        }
                        break;
                    default: return;
                }

                display.setText(String.valueOf(result));
                num1 = result;
                operator = "";
            }
        });
    }
    public void setNumberButtonStyle(Button button) {
        button.setPrefSize(100, 100);
        button.setStyle("-fx-font-size: 18px; -fx-background-color: #95e695");
    }
    public void setButtonStyle(Button button) {
        button.setPrefSize(100, 100);
        button.setStyle("-fx-font-size: 18px; -fx-background-color: #ff9ca2");
    }
}

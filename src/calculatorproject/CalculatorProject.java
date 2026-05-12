/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package calculatorproject;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CalculatorProject extends Application {
    double firstNumber=0;
    String operator="";
    
    @Override
    public void start(Stage stage) {
        TextField display=new TextField();
        display.setEditable(false);
        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        Button btn0=new Button("0");
        Button btn1=new Button("1");
        Button btn2=new Button("2");
        Button btn3=new Button("3");
        Button btn4=new Button("4");
        Button btn5=new Button("5");
        Button btn6=new Button("6");
        Button btn7=new Button("7");
        Button btn8=new Button("8");
        Button btn9=new Button("9");
        Button btnAdd=new Button("+");
        Button btnSub=new Button("-");
        Button btnMul=new Button("*");
        Button btnDiv=new Button("/");
        Button btnMod=new Button("%");
        Button btnRoot=new Button("√");
        Button btnSquare = new Button("x²");
        Button btnCube=new Button("x³");
        Button btnFour=new Button("x4");
        Button btnEqual=new Button("=");
        Button clear=new Button("C");
        Button dot=new Button(".");
        grid.add(btn0,0,0);
        grid.add(btn1,1,0);
        grid.add(btn2,2,0);
        grid.add(btn3,0,1);
        grid.add(btn4,1,1);
        grid.add(btn5,2,1);
        grid.add(btn6,0,2);
        grid.add(btn7,1,2);
        grid.add(btn8,2,2);
        grid.add(btn9,0,3);
        grid.add(btnAdd,1,3);
        grid.add(btnSub,2,3);
        grid.add(btnMul,0,4);
        grid.add(btnDiv,1,4);
        grid.add(btnMod,2,4);
        grid.add(btnRoot,0,5);
        grid.add(btnSquare,1,5);
        grid.add(btnCube,2,5);
        grid.add(btnFour,0,6);
        grid.add(btnEqual,1,6);
        grid.add(clear,2,6);
        grid.add(dot,0,7);
        
        
        btn0.setOnAction(e->
                display.setText(display.getText()+"0"));
        btn1.setOnAction(e->
                display.setText(display.getText()+"1"));
         btn2.setOnAction(e->
                display.setText(display.getText()+"2"));
          btn3.setOnAction(e->
                display.setText(display.getText()+"3"));
           btn4.setOnAction(e->
                display.setText(display.getText()+"4"));
            btn5.setOnAction(e->
                display.setText(display.getText()+"5"));
             btn6.setOnAction(e->
                display.setText(display.getText()+"6"));
              btn7.setOnAction(e->
                display.setText(display.getText()+"7"));
               btn8.setOnAction(e->
                display.setText(display.getText()+"8"));
                btn9.setOnAction(e->
                display.setText(display.getText()+"9"));
                
                
            dot.setOnAction(e->
                    display.setText(display.getText()+"."));
            clear.setOnAction(e->
                    display.clear());
            
            btnAdd.setOnAction(e->{
                firstNumber=Double.parseDouble(display.getText());
                operator="+";
                display.clear();
            });
            btnSub.setOnAction(e->{
                firstNumber=Double.parseDouble(display.getText());
                operator="-";
                display.clear();
            });
              btnMul.setOnAction(e->{
                firstNumber=Double.parseDouble(display.getText());
                operator="*";
                display.clear();
            });
                btnDiv.setOnAction(e->{
                firstNumber=Double.parseDouble(display.getText());
                operator="/";
                display.clear();
            });
                  btnMod.setOnAction(e->{
                firstNumber=Double.parseDouble(display.getText());
                operator="%";
                display.clear();
            });
                  btnRoot.setOnAction(e->{
                      firstNumber=Double.parseDouble(display.getText());
                      operator="√";
                      display.clear();
                  });
                  btnSquare.setOnAction(e->{
                      firstNumber=Double.parseDouble(display.getText());
                      operator="x²";
                      display.clear();
                  });
                  btnRoot.setOnAction(e->{
                      double number=Double.parseDouble(display.getText());
                      double result=Math.sqrt(number);
                      display.setText(String.valueOf(result));
                  });
                  btnSquare.setOnAction(e->{
                      double number=Double.parseDouble(display.getText());
                      double result=number*number;
                      display.setText(String.valueOf(result));
                  });
                   btnCube.setOnAction(e->{
                      double number=Double.parseDouble(display.getText());
                      double result=number*number*number;
                      display.setText(String.valueOf(result));
                  });
                    btnFour.setOnAction(e->{
                      double number=Double.parseDouble(display.getText());
                      double result=number*number*number*number;
                      display.setText(String.valueOf(result));
                  });
                  
                  btnEqual.setOnAction(e->{
                      double secondNumber=Double.parseDouble(display.getText());
                      double result=0;
                      if(operator.equals("+")){
                          result=firstNumber+secondNumber;
                      }
                      else if(operator.equals("-")){
                          result=firstNumber-secondNumber;
                      }
                       else if(operator.equals("*")){
                          result=firstNumber*secondNumber;
                      }
                       else if(operator.equals("/")){
                          result=firstNumber/secondNumber;
                      }
                       else if(operator.equals("%")){
                          result=firstNumber%secondNumber;
                      }
                       
                      display.setText(String.valueOf(result));
                  });
                  VBox root=new VBox(20,display,grid);
                  root.setAlignment(Pos.CENTER);
                  Scene scene=new Scene(root,350,450);
                  stage.setTitle("Calculator");
                  stage.setScene(scene);
                  stage.show();
       
    }

    public static void main(String[] args) {
        launch(args);
    }
    
}

import javafx.scene.control.Button;
import javafx.scene.control.Slider;

public class Toolbar extends UiDecorator {


    public Toolbar() {


        //toolbar
        //FIXME Find something better thats same concept

        //all buttons here
//FIXME Add buttons for all utensils
        // Pen, PenX, Highlighter, HighlighterX
        Button LB1 = new Button("Tool 1");
        Button LB2 = new Button("Tool 2");
        Button LB3 = new Button("Tool 3");
        Button LB4 = new Button("Tool 4");
        Button LB5 = new Button("Undo");


        //listner for button 1
        LB1.setOnAction(e ->{
            System.out.println("LB1 pressed");
        });

        //listner for button 2
        LB2.setOnAction(e ->{
            System.out.println("LB2 pressed");
        });

        //listner for button 3

        LB3.setOnAction(e ->{
            System.out.println("LB3 pressed");
        });

        //listner for button 4
        LB4.setOnAction(e ->{

        });

        //listner for button 5
        LB5.setOnAction(e ->{
            System.out.println("LB5 pressed");
        });


        // Possible future updates-- Button(String text, Node icon);


        // container for slider
        // probably not necessary

        //slider
        Slider slider = new Slider();


    }


}

import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;

public class MyToolbar extends UiDecorator {


    public void MyBar(Scene scene) {
        //toolbar
        //FIXME Find something better thats same concept

        Pane tools = new Pane();


        //all buttons here
//FIXME Add buttons for all utensils
        // Pen, PenX, Highlighter, HighlighterX
        Button LB1 = new Button("Tool 1");
        Button LB2 = new Button("Tool 2");
        Button LB3 = new Button("Tool 3");
        Button LB4 = new Button("Tool 4");
        Button LB5 = new Button("Undo");

// add the tools for
        tools.getChildren().addAll(LB1, LB2, LB3, LB4, LB5);

        // Possible future updates-- Button(String text, Node icon);


        // container for slider
        // probably not necessary

        //slider
        Slider slider = new Slider();

        UtensilTemplate pen = new Pen();
        UtensilTemplate h = new Highlighter();


        //listner for button 1
        LB1.setOnAction(e ->{

            // just setup the pen here
            pen.makeUtensil();

            System.out.println("LB1 pressed");
        });

        //listner for button 2
        LB2.setOnAction(e ->{

            h.makeUtensil();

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

    }

    //public


}

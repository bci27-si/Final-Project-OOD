import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;

public class UiClass extends Application {

    @Override
    public void start(Stage mainStage) throws Exception {
        mainStage.setTitle("PAD APP");
        mainStage.setResizable(true);


        // create the pad object to get dimensions from


        // create a canvas
        Canvas canvas = new Canvas();// get pad size with getter  question
        //canvas.contains();
        //canvas.add();
        //canvas.paint(); graphics g



        // create a layout

        // Set the size of tha main window
        //Scene scene = new Scene(mainStage, 700, 800);

        // basic layout

        //canvas

        //toolbar

        //all buttons here


        // container for slider

        //slider



    }
// ("")
    // probably will use decorator of facade for this ui. Canvas will be the sort of main baby

    // command pattern will directly connect commands to the interfcae.
    // this will connect to the main for PadApp. Ui Gets run et. need to figure out how first everything sort of goes together





    /*

    JavaFx Components I will be using in priority coding order:

            - Canvas
            - Button
            - Toolbar
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/ToolBar.html

            - Slider



            Nice to have (In order of... "I Want"):
            - ToolTip
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/skin/TooltipSkin.html#%3Cinit%3E(javafx.scene.control.Tooltip)

            - Toggle Button (Highlights Active Tool)
                https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.controls/javafx/scene/control/ToggleButton.html

            - ContextMenu
                (Popup Menu when a user selects a tool-> allows for tool specific changes on the fly SUBVIEW B2)
            - ColorPicker


            - canvas
                https://docs.oracle.com/javafx/2/canvas/jfxpub-canvas.htm
                ** quite useful for what im doing **
     */

}

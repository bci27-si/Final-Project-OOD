import javafx.scene.paint.Color;
import javafx.scene.canvas.GraphicsContext;

import java.awt.*;

public class Pen extends UtensilTemplate {

    @Override
    public String utensilWidth(GraphicsContext gc) {
        ;
        // in px, scale of 100

        gc.setFill(Color.BLACK);
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(this.width = 3.0);


        return "Pen class wdt";//"DEFAULT Utensil Width: ";
    }

    @Override
    public String utensilTransparency(GraphicsContext gc) {
        this.transparency = 10.0;
        // scale of 10



        return "Pen class trs";//"Default Utensil Transparency: ";
    }


}

import javafx.scene.canvas.GraphicsContext;

public class Highlighter extends UtensilTemplate {


    @Override
    public String utensilWidth() {
        this.width = 10.0;
        // in px, scale of 100

        return "DEFAULT Utensil Width: " ;
    }

    @Override
    public String utensilTransparency() {
        // scale of 10
        this.transparency = 5.0;

        return "Default Utensil Transparency: ";
    }


}

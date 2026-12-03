/**
 * Utensil Template parent class, contains methods:
 * String makeUtensil()
 * String utensilWidth()
 * String utensilTransparency()
 *
 */
// change to template with the most basic things inthe template
public abstract class UtensilTemplate {

    // standard width of the utensil
    double width;
    double transparency;

    //uses open closed principle. open to having new tools added without needing a redesign of one or more classes.

    /*
    line width - stroke attribute graphics context javafx
     */
    public String makeUtensil(){

        utensilWidth();
        utensilTransparency();

        return "Utensil: Width: " + width + " Transparency: " + transparency;
    }

    public abstract String utensilWidth();
    public abstract String utensilTransparency();

    //=========================

}
    /*
    UtensilTemplate(double width, double transparency) {
        this.width = width;
        this.transparency = transparency;
    }
    */

/*
    public String utensilWidth(double wth){


        return "Utensil Width: " + wth;
    }

    public String utensilTransparency(double transparency){


        return "Utensil Transparency: " + transparency;
    }
*/

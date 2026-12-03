public class Pen extends UtensilTemplate {

    @Override
    public String utensilWidth() {
        this.width = 3.0;
        // in px, scale of 100

        return "Pen class wdt";//"DEFAULT Utensil Width: ";
    }

    @Override
    public String utensilTransparency() {
        this.transparency = 10.0;
        // scale of 10

        return "Pen class trs";//"Default Utensil Transparency: ";
    }


}

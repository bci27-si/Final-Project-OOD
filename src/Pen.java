public class Pen extends UtensilFactory{

    @Override
    public String utensilWidth() {
        width = 3.0;
        // in px, scale of 100


        return "Pen class wdt";//"DEFAULT Utensil Width: ";
    }

    @Override
    public String utensilTransparency() {
        transparency = 10.0;
        // scale of 10

        return "Pen class trs";//"Default Utensil Transparency: ";
    }


}


public class PadTemplate {

    private boolean hasGrid;
    private boolean hasLines;

    boolean hasGridSnap;
    // invisible snap points if the visual grid is not visible

    private int bg;
    //private int fg;

    private int padWidth;
    private int padHeight;

    private static String pad;
    // type of canvas


    /*

    template class for types of drawing pads
    will contain defaults, such as width, height, color, lines / grid for available pads.

     */

    public void displayBackground(){
        // maybe swap this out for start method

    }

    public void createCanvas(){
        // sets size (width, length)
        // bg color, or img

    }

    public void useInput(){

        // utensils handled here
    }

    public int gridSnap(){
        if(!hasGridSnap){
            // sets snapping logic for invisible grid

            System.out.println("NOt sure why you called this method");
            return 0;
        }

        // probably default of 100 *100 grid
        // can update later based on screensize
        return 100;
    }


    // Below setup the boolean getters and setters

    //=========================



}


/**
 * This program calculates the surface gravity of a selected
 * planet in our solar system using mass and diameter
 *
 * Milind Tuladhar
 * Nov 10
 */
public class PlanetGravity
{
    public static void main(String args[]){
        String planet = "Uranus";
        double diameter = 51118;
        double mass= 8.683e25;
        
        //to calculate surface gravity
        double gravity = calculateGravity(mass,diameter);
        
        //Display information neatly
        displayHeader();
        displayPlanetData(planet,diameter,mass,gravity);
    }
   
   public static double calculateGravity(double mass, double diameter){
       double G = 6.67e-11;
       double radius= (diameter/2)*1000;
       
       double gravity = (G*mass)/Math.pow(radius,2);
       
       //change the value of gravity to 3 significant figures
       double gravity2 = (int)(gravity*100)/100.0;
    
       return gravity2;
   }
   
   public static void displayHeader(){
        System.out.println("\t\tPlanetary Data");
        System.out.println("Planet\tDiameter (km)\tMass (kg)\tg (m/s^)");
        System.out.println("--------------------------------------------------");
   }
   
   public static void displayPlanetData(String planet, double diameter, double mass, double gravity){
       System.out.println(planet + "\t" + diameter + "\t\t"+ mass + "\t"+gravity);
       
   }
}
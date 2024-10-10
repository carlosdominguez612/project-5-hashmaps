package week_5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static input.InputUtils.*;

/**
 * In Minnesota, we have many lakes. The Minnesota Pollution Control Agency monitors water quality,
 * as part of monitoring Minnesota's environment.
 *
 * One of the measures of lake quality is clarity - how far can you see down into the water?
 * (If you are interested, more info https://www.pca.state.mn.us/water/what-water-clarity-tells-us
 * and https://www.minneapolisparks.org/park_care__improvements/water_resources/lake_water_resources/)
 *
 * Clarity is measured in distance.  A higher distance usually means better water quality.
 *
 * For swimming, going to the beach etc... it's better to have higher water quality.
 * A common recommendation is at least 4 feet or more, for swimming and other water recreation.
 *
 * Finish this program to add and edit lake clarity measurements,
 * and to search for lakes that have the recommended water clarity.
 */

public class Question_2_Lake_Quality {
    
    public static void main(String[] args) {
        
        Map<String, Double> lakeClarities = new HashMap<>();
        lakeClarities.put("Bde Maka Ska", 7.2);
        lakeClarities.put("Harriet", 5.3);
        lakeClarities.put("Powderhorn", 1.8);
        lakeClarities.put("Nokomis", 2.4);
        
        
        while (yesNoInput("Do you want to add or update a lake clarity?")) {
            String lakeName = stringInput("Enter the lake name");
            double clarity = positiveDoubleInput("Enter the clarity, in feet");
            updateClarity(lakeClarities, lakeName, clarity);
        }
        
        // Decide which lakes are suitable for swimming
        
        double minSwimmingClarity = 4.0;   // four feet of clarity
        List<String> swimmingLakes = getSwimmingLakes(lakeClarities, minSwimmingClarity);
    
        System.out.println("These lakes are suitable for swimming: " + swimmingLakes);
        
    }

    public static void updateClarity(Map<String, Double> lakeClarities, String lake, double clarity) {
        

        // If the lake name is already in the HashMap, then overwrite the previous clarity value with the new clarity.
        // you don't need to return anything. (Make sure you know why?)

        // adding to HashMap or updating existing values
        lakeClarities.put(lake, clarity);
        
    }
    
    public static List<String> getSwimmingLakes(Map<String, Double> lakeClarities, double minClarity) {
        

        // Example: if lakeClarities = {"Nokomis"=2.3, "Como"=4.9, "Harriet"=4.0, "Bde Maka Ska"=5.2}
        // and minClarity = 4.0
        // Return a list of ["Como", "Harriet", "Bde Maka Ska"]
        // The order of lakes in this list is not important.

        // new empty ArrayList that will hold String lake values
        List<String> swimmingLakes = new ArrayList<>();

        for (String lakeClarity : lakeClarities.keySet()) { // loop through each String key (lake) in HashMap
            double distance = lakeClarities.get(lakeClarity); // new variable that holds the value of key
            if (distance >= minClarity) { // if value is greater than or equal to minClarity (4.0), then...
                swimmingLakes.add(lakeClarity); // add key (lake) to ArrayList
            }
        }
        
        return swimmingLakes; // return ArrayList to main method
        
    }

    
}

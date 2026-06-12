package week_5;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static input.InputUtils.*;

/**
  *  This program contains an example set of data about individual campsites for one day at a campground.
  *  People who want to stay at a campsite can make reservations. 
  *  This program will search the campsite data and return a list of sites that match a user's search criteria, 
  *  and are available.
  *
  *  
  *  In this program, the user will enter information about the type of campsite they want, and 
  *  your program will search for matching campsites, and return a list of campsites that are available. 
  *  
  *  Each campsite has a unique number 
  *  Each campsite has a type ("RV" or "TENT")
  *  Campsites may or may not have water at the site, stored under a "has_water" key with a value of "YES" or "NO"
  *  Campsites can be reserved, stored in a reserved key with a value of "RESERVED" or "AVAILABLE"
  *  
  *  Finish the getMatchingSites method. 
  *  Search the siteInfo Map (the global variable) and return a List of campsites that match 
  *  the search criteria AND are available.
  *
  *    - For example, if the user wants an RV campsite and wants water, then campsite 1 and 2 and 8 and 10 match,
  *    but only 2 and 8 and 10 are available. Return a list of [2, 8, 10]
  *
  *    - For example, if the user wants a TENT campsite and does not want water, then campsites 4, 5, 6 match,
  *    but only 4 and 5 are available. Return a list [4, 5]
  *
  *    - For example, if the user wants a TENT campsite and does want water, then site 3 matches,
  *    but it is reserved. Return an empty list []
 */

public class Question_4_Camping_Reservations {
    
    
    /*  Example individual campsite data. Do not modify this.

     The keys are:

     "type" the intended purpose of this type of site, for recreational vehicles (RV) or tents (TENT).
     "has_water" whether a water connection/faucet is provided at the site or not, "YES" or "NO".
     "not_allowed" A tent is usually permitted at an RV site, and RVs can use tent sites, unless specified here. For example, site 4 only allows tents, no RVs.
     "all_year" Some sites are only open during the summer (SUMMER_ONLY), others are open all year (AVAILABLE).
     "availability" whether the site is currently available, or is reserved

     You will need to work with the type, has_water and availability data.
     You will not need to use, and can ignore, the not_allowed and all_year data for this program.

     */
    private static Map<String, String> site1 = Map.of("type", "RV", "has_water", "YES", "not_allowed", "TENT", "availability", "RESERVED", "all_year", "AVAILABLE");
    private static Map<String, String> site2 = Map.of("type", "RV", "has_water", "YES", "not_allowed", "TENT", "availability", "AVAILABLE", "all_year", "AVAILABLE");
    private static Map<String, String> site3 = Map.of("type", "TENT", "has_water", "YES", "not_allowed", "RV", "availability", "RESERVED", "all_year", "AVAILABLE");
    private static Map<String, String> site4 = Map.of("type", "TENT", "has_water", "NO", "not_allowed", "RV", "availability", "AVAILABLE", "all_year", "AVAILABLE");
    private static Map<String, String> site5 = Map.of("type", "TENT", "has_water", "NO", "not_allowed", "RV", "availability", "AVAILABLE", "all_year", "AVAILABLE");
    private static Map<String, String> site6 = Map.of("type", "TENT", "has_water", "NO", "not_allowed", "RV", "availability", "RESERVED", "all_year", "SUMMER_ONLY");
    private static Map<String, String> site7 = Map.of("type", "RV", "has_water", "NO", "not_allowed", "TENT", "availability", "AVAILABLE", "all_year", "SUMMER_ONLY");
    private static Map<String, String> site8 = Map.of("type", "RV", "has_water", "YES", "not_allowed", "TENT", "availability", "AVAILABLE", "all_year", "SUMMER_ONLY");
    private static Map<String, String> site9 = Map.of("type", "RV", "has_water", "NO", "not_allowed", "TENT", "availability", "RESERVED", "all_year", "SUMMER_ONLY");
    private static Map<String, String> site10 = Map.of("type", "RV", "has_water", "YES", "not_allowed", "TENT", "availability", "AVAILABLE", "all_year", "SUMMER_ONLY");
    
    // Map of all the site reservation data. Do not modify this.
    // Use this Map in your getMatchingSites method.
    // Notice that the site names are String values, not integers.
    static Map<String, Map<String, String>> siteInfo = Map.of("1", site1, "2", site2, "3", site3, "4", site4, "5", site5, "6", site6, "7", site7, "8", site8, "9", site9, "10", site10);
    
    
    public static void main(String[] args) {
        
        // You do not need to modify the main method.
    
        List<String> siteTypes = List.of("RV", "TENT");
    
        String siteType;
        
        do {
            siteType = stringInput("Do you want to reserve an RV or TENT site? Enter RV or TENT.").toUpperCase();
        } while (!siteTypes.contains(siteType));
        
        boolean needWater = yesNoInput("Do you want water at the site?");
        
        List<String> availableSiteNames = getMatchingSites(siteType, needWater);
    
        if (availableSiteNames.isEmpty()) {
            System.out.println("No sites match your search");
        } else {
            System.out.println("These sites are available: " + availableSiteNames);
        }
        
    }
    
    static List<String> getMatchingSites(String siteType, boolean needWater) {

        // search the siteInfo Map (the global variable) and return a List of
        // sites that match the search criteria AND are available.
        //
        // For example, if the user wants an RV campsite and wants water, then campsite "1" and "2" and "8" and "10" match,
        // but only "2" and "8" and "10" are available. Return a list of ["2", "8", "10"]
        //
        // For example, if the user wants a TENT campsite and does not want water, then campsites "4", "5", "6" match,
        // but only "4" and "5" are available. Return a list ["4", "5"]
        //
        // For example, if the user wants a TENT campsite and does want water, then campsite "3" matches,
        // but it is reserved. Return an empty list []
        //
        // Notice that the site names are String data, not int values.


        /* List of sites that have availability set to "AVAILABLE"
         not to be confused with all_year availability.
         Using this as a check to verify results*/
        List<String> availableSites = new ArrayList<>();

        /*The following for-loop and nested for-loop are used for adding the sites where
        * availability is set to "Available" - to the availableSites ArrayList*/
        for (String siteName : siteInfo.keySet()) { // loop through the key-values of siteInfo HashMap
            Map<String, String> oneSiteDetails = siteInfo.get(siteName); // store as Map<> type the values of each key in siteInfo HashMap - in new variable.
                                                                        // The values so happen to be the individual nested HashMaps
                                                                        // now you can deal with individual nested HashMaps

            // nested for-loop to go through each key-value pair of individual nested HashMap
            for (String available : oneSiteDetails.keySet()) {
                if (oneSiteDetails.get("availability").equals("AVAILABLE")) { // if the value of the key "availability"
                                                                            // is equal to "AVAILABLE"...

                    availableSites.add(siteName); // ...Do this. Add the key (which is the site number) to the
                                                // availableSites ArrayList

                    break; // break to add key only once to the list
                }
            }
        }
        System.out.println("These are the available sites: " + availableSites); // Can be removed, but using as a way to check for valid results

        /* List of sites that are available AND match the search criteria*/
        List<String> matchingSites = new ArrayList<>();

        /*The following for-loop and nested for-loop are used for adding the sites where
         * type is equal to siteType (user input) and has_water is equal to needWater (user input) - to the searchCriteria ArrayList*/
        for (String siteName : siteInfo.keySet()) { // loop through the key-values of siteInfo HashMap
            Map<String, String> oneSiteDetails = siteInfo.get(siteName); // store as Map<> type the values of each key in siteInfo HashMap - in new variable
            // the values so happen to be the individual nested HashMaps
            // now you can deal with individual nested HashMaps

            // if user enters yes or y for needWater
            if (needWater) {
            for (String available : oneSiteDetails.keySet()) {
                if (oneSiteDetails.get("type").equals(siteType) && // if value of type is equal to rv or tent (user input)
                    oneSiteDetails.get("has_water").equals("YES") && //user entered yes or y
                        oneSiteDetails.get("availability").equals("AVAILABLE")) { // if value of availability is "AVAILABLE"
                            matchingSites.add(siteName); // add site to matchingSites ArrayList
                            break; // break to add site only once to list.
                        }
                    }
                }

            // if user enters no or n for needWater
            if (!needWater) {
                for (String available : oneSiteDetails.keySet()) {
                    if (oneSiteDetails.get("type").equals(siteType) && // if value of type is equal to rv or tent (user input)
                        oneSiteDetails.get("has_water").equals("NO") && //user entered yes or y
                        oneSiteDetails.get("availability").equals("AVAILABLE")) { // if value of availability is "AVAILABLE"
                        matchingSites.add(siteName); // add site to matchingSites ArrayList
                        break; // break to add site only once to list.
                    }
                }
            }

        }
        System.out.println("These are the matching sites: " + matchingSites); //Can be removed, but using as a way to check for valid results

        return matchingSites; // return matchingSites ArrayList to main method

    }

}
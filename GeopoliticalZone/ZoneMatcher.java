
import java.util.Scanner;

public class ZoneMatcher {

    Scanner input = new Scanner(System.in);


    public enum Zone {

        NORTH_CENTRAL(new String[]{"benue", "fct", "kogi", "kwara", "nasarawa", "niger", "plateau"}),

        NORTH_WEST(new String[]{"kaduna", "katsina", "kano", "kebbi", "sokoto", "jigawa", "zamfara"}),

        NORTH_EAST(new String[]{"adamawa", "bauchi", "borno", "gombe", "taraba", "yobe"}),

        SOUTH_EAST(new String[]{"abia", "anambra", "ebonyi", "enugu", "imo"}),

        SOUTH_SOUTH(new String[]{"akwa-ibom", "bayelsa", "cross-river", "delta", "edo", "rivers"}),

        SOUTH_WEST(new String[]{"ekiti", "lagos", "osun", "ondo", "ogun", "oyo"});


        private String[] zoneStates;


        Zone(String[] states) {

            this.zoneStates = states;

        }


        // Method to check whether a state belongs to this zone

        public boolean containsState(String stateName) {

            for (int stateIndex = 0; stateIndex < zoneStates.length; stateIndex++) {

                if (zoneStates[stateIndex].equalsIgnoreCase(stateName)) {

                    return true;

                }

            }

            return false;

        }

    }


    // Method to search through all the geopolitical zones

    public Zone findZone(String stateName) {

        Zone[] allZones = Zone.values();


        for (int zoneIndex = 0; zoneIndex < allZones.length; zoneIndex++) {

            if (allZones[zoneIndex].containsState(stateName)) {

                return allZones[zoneIndex];

            }

        }

        return null;

    }


    public static void main(String[] args) {

        ZoneMatcher matcher = new ZoneMatcher();


        System.out.print("Enter a Nigerian state: ");

        String userState = matcher.input.nextLine();


        Zone matchedZone = matcher.findZone(userState);


        if (matchedZone != null) {

            System.out.println(userState + " belongs to " + matchedZone);

        }

        else {

            System.out.println("State not found.");

        }

    }

}


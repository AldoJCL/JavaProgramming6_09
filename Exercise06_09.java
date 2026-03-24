public class Exercise06_09 {

    // Converts a value from feet to meters
    public static double footToMeter(double foot) {
        return 0.305 * foot;
    }

    // Converts a value from meters to feet
    public static double meterToFoot(double meter) {
        return 3.279 * meter;
    }

    public static void main(String[] args) {

        // Prints the table header
        System.out.println("Feet    Meters           Meters    Feet");
        System.out.println("--------------------------------------------");

        // Start the right side of the table at 20 meters
        double meters = 20.0;

        // Loop from 1 to 10 for the left-side feet values
        // At the same time, increase the meters value by 5 each row
        for (double feet = 1.0; feet <= 10.0; feet++) {

            // Print one row with:
            // left side: feet -> meters
            // right side: meters -> feet
            System.out.printf("%-7.1f %-16.3f %-9.1f %.3f%n",
                    feet, footToMeter(feet), meters, meterToFoot(meters));

            // Move to the next meters value for the next row
            meters += 5.0;
        }
    }
}
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // Create a HashMap object
        HashMap<String, String> capitalCities = new HashMap<>();

        // Add keys and values (Country, Capital)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Vienna");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key
        capitalCities.put("USA", "Washington DC");

        // Print the HashMap
        System.out.println(capitalCities);
    }
}

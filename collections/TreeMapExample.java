import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        // Create a TreeMap object
        TreeMap<String, String> capitalCities = new TreeMap<>();

        // Add keys and values (Country, Capital)
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Austria", "Vienna");
        capitalCities.put("Norway", "Oslo");
        capitalCities.put("Norway", "Oslo"); // Duplicate key
        capitalCities.put("USA", "Washington DC");

        // Print the TreeMap
        System.out.println(capitalCities);
    }
}

/*Create a program that stores a mapping of country codes to country names using a HashMap.
Add at least 5 country codes and their corresponding country names to the map. Then, print the map.
 */
package CollectionFramework;
import java.util.HashMap;

public class A3 {
    public static void main(String[] args) {
        System.out.println("country code examples");
        HashMap<String,String> countrycodes= new HashMap<>();
        countrycodes.put("IN","INDIA");
        countrycodes.put("USA","UNITED STATES");
        countrycodes.put("JP","JAPAN");
        countrycodes.put("CA","CANADA");
        countrycodes.put("UK","UNITED KINGDOM");
        System.out.println("country codes:"+countrycodes);
    }
}

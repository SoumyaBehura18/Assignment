//Modify the library catalog example to use a TreeSet to store the books in the catalog, sorted by title.
package CollectionFramework;
import java.util.TreeSet;

public class A4 {
    public static void main(String[] args) {
        System.out.println("library collection");
        TreeSet<String> librarybooks= new TreeSet<>();
        librarybooks.add("how to become rich");
        librarybooks.add("hist");
        librarybooks.add("geo");
        librarybooks.add("gk");
        librarybooks.add("politics");
        System.out.println("library collection"+librarybooks);
    }
}

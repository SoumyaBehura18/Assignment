/*Create a program that stores a list of student names using an ArrayList. Add at least 5 student names to the list.
Then, print the list of student names.*/
package CollectionFramework;
import java.util.ArrayList;

public class A1 {
    public static void main(String[] args) {
        System.out.println("arraylist example");
        ArrayList<String> students= new ArrayList<>();
        students.add("sita");
        students.add("gita");
        students.add("soms");
        students.add("soumya");
        students.add("souma");
        System.out.println("student names:"+students);
    }
}

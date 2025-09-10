/*Create a program that stores a set of unique email addresses using a HashSet. Add at least 5 email addresses to the set.
 Ensure that there are no duplicate email addresses in the set. Then, print the set of email addresses.
 */
package CollectionFramework;
import java.util.HashSet;

public class A2 {
    public static void main(String[] args) {
        System.out.println("hashset examples");
        HashSet<String> emails= new HashSet<>();
        emails.add("abc@gmail.com");
        emails.add("cda@gmail.com");
        emails.add("bca@gmail.com");
        emails.add("ba@gmail.com");
        emails.add("bc@gmail.com");

        System.out.println("all emails"+emails);
    }
}

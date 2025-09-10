/*Create a LinkedList of integers. Write a method to reverse the order of the elements in the list.
 */
package Lists;
import java.util.LinkedList;
import java.util.Arrays;

public class B3 {
    public static LinkedList<Integer> reverseList(LinkedList<Integer> list) {
        LinkedList<Integer> reversed = new LinkedList<>();
        for (Integer num : list) {
            reversed.addFirst(num);
        }
            return reversed;
        }
    public static void main(String[] args) {
          LinkedList<Integer> numbers = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
          System.out.println("Original List: " + numbers);
          LinkedList<Integer> reversed = reverseList(numbers);
          System.out.println("Reversed List: " + reversed);
        }
}



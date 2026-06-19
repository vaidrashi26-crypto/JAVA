import java.util.ArrayList;
import java.util.Collections;
public class arraylist {
    public static void main()
    {
        ArrayList<Integer> list= new ArrayList<Integer>();

        // Adding elements to the ArrayList
            list.add(1);
            list.add(2);
            list.add(3);
            System.out.println(list);

            // Retrieving an element from the ArrayList
            int ele = list.get(1);
            System.out.println("Element at index 1: " + ele);

            // Adding an element at a specific index
            list.add(1, 4);
            System.out.println("After adding 4 at index 1: " + list);

            //Setting an element at a specific index
            list.set(2, 5);
            System.out.println("After setting index 2 to 5: " + list);
             
            //Deleting an element from the ArrayList
            list.remove(1);
            System.out.println("After removing element at index 1: " + list);

            //Size of the ArrayList
            int size = list.size();
            System.out.println("Size of the ArrayList: " + size);

            //Looping through the ArrayList
            System.out.println("Elements in the ArrayList:");
            for(int i=0; i<list.size(); i++)
            {
                System.out.println(list.get(i));
            }

            //Sorting the ArrayList
            Collections.sort(list);
            System.out.println("After sorting the ArrayList: " + list);
    }
}

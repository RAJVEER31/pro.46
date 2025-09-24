import java.util.ArrayList;
import java.util.HashSet;

public class UniqueElementsFinder {

    public static ArrayList<String> findUniqueElements(ArrayList<String> inputList) {
        ArrayList<String> uniqueList = new ArrayList<>();
        HashSet<String> seenElements = new HashSet<>();
        for (String element : inputList) {
            if (seenElements.add(element)) {
                uniqueList.add(element);
            }
        }
        return uniqueList;
    }

    public static void main(String[] args) {
        ArrayList<String> myList = new ArrayList<>();
        myList.add("apple");
        myList.add("banana");
        myList.add("apple");
        myList.add("orange");
        myList.add("banana");

        ArrayList<String> uniqueItems = findUniqueElements(myList);
        System.out.println("Original list: " + myList);
        System.out.println("Unique elements: " + uniqueItems);
    }
}
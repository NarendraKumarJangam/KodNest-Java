public class ArraySearch {
    void search(int arr[], int key) {
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element found at " + i + " index");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Element not found");
        }

    }
}

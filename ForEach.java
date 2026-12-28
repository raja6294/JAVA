

public class ForEach {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // Using for-each loop to iterate through the array
        for (int num : arr) {
            System.out.println(num);
        }
        for (int i=0; i<arr.length; i++){
          arr[i]= arr[i]*2;
        }
        for (int num : arr) {
            System.out.println("Element after doubling: " + num);
        }


    }
}
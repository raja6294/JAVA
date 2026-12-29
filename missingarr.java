public class missingarr {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6}; // Example array with a missing number
        int n = arr.length + 1; // Total numbers should be n (including the missing one)
        
        // Calculate the expected sum of numbers from 1 to n
        int expectedSum = n * (n + 1) / 2;
        
        // Calculate the actual sum of the array
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        
        // The missing number is the difference between expected and actual sums
        int missingNumber = expectedSum - actualSum;
        
        System.out.println("The missing number is: " + missingNumber);
    }
}
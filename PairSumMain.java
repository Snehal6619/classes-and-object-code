/*  Search for a pair with a given sum in an array.
Given an array arr[] of n integers and a target value, the task is to find whether there is a pair of elements in the array whose sum is equal to target. This problem is a variation of 2Sum problem.
Examples: 
Input: arr[] = [0, -1, 2, -3, 1], target = -2
Output: true
Explanation: There is a pair (1, -3) with the sum equal to given target, 1 + (-3) = -2.
Input: arr[] = [1, -2, 1, 0, 5], target = 0
Output: false
Explanation: There is no pair with sum equals to given target */
class PairSum {
     int[] arr; // Array to store values

    // Function to check if a pair with the given sum exists
    boolean pairWithSum(int[] arr,int target) {
	arr = arr;
        int n = arr.length;

        // Check all possible pairs
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    return true; // Pair found
                }
            }
        }
        return false; // No pair found
    }
}

public class PairSumMain{
    public static void main(String[] args) {
        // Create an object of PairSum
        PairSum obj = new PairSum();

        // Test case 1
        int arr1[] = {0, -1, 2, -3, 1};
        int target1 = -2;
	boolean res=obj.pairWithSum(arr1,target1);
	System.out.println("outcome of case 1");
        System.out.println(res); // Output: true

        // Test case 2
        int arr2[] = {1, -2, 1, 0, 5};
        int target2 = 0;
	boolean res1=obj.pairWithSum(arr2,target2);
	System.out.println("outcome of case 1");
        System.out.println(res1); // Output: false
    }
}
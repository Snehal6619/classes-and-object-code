/*Q2. Rearrange an array such that arr[i] = i
Given an array of elements of length n, ranging from 0 to n – 1. 
All elements may not be present in the array.
 If the element is not present then there will be -1 present in the array. 
 Rearrange the array such that arr[i] = i and if i is not present, display -1 at that place.
Examples: 
Input: arr[] = [-1, -1, 6, 1, 9, 3, 2, -1, 4, -1]
Output: [-1, 1, 2, 3, 4, -1, 6, -1, -1, 9]
Explanation: In range 0 to 9, all except 0, 5, 7 and 8 are present. Hence, we print -1 instead of them.
Input: arr[] = [0, 1, 2, 3, 4, 5] 
Output: [0, 1, 2, 3, 4, 5]
Explanation: In range 0 to 5, all numbers are present.

Your Task: You have to create class name as ReArrange with constructor and methods 
ReArrange(int a[]): this function is used for accept array as parameter
int [] getReArrange(): this function can rearrange all arrays and return it.*/

class ReArrange{
  private int[] arr; // Store the input array

    // Function to rearrange the array
    int[] getReArrange(int a[]) {
       //caluclate length of array
        int n = a.length;
	arr = a;    //copy array
        int[] result = new int[n]; // Create an array to store the rearranged values

        // Initialize result array with -1
        for (int i = 0; i < n; i++) {
            result[i] = -1;            //resultarray madhe saglya value -1 store kelya
        }

        // Place elements in their correct positions
        for (int i = 0; i < n; i++) {
            if (arr[i] >= 0 && arr[i] < n) {
                result[arr[i]] = arr[i]; // Place element at its correct index
            }
        }

        return result;
    }
}
public class Re{
public static void main(String x[])
{
ReArrange p=new ReArrange();
 int a[] = {-1, -1, 6, 1, 9, 3, 2, -1, 4, -1};
 int []ar=p.getReArrange(a);

 for(int i=0;i<10;i++)
 {
  System.out.print(" "+ar[i]);
 }
}
}
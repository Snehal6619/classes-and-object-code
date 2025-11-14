/*Given two arrays a[] and b[], the task is find intersection of the two arrays. Intersection of two arrays is said to be elements that are common in both arrays. The intersection should not count duplicate elements and the result should contain items in any order.
Input: a[] = {1, 2, 1, 3, 1},  b[] = {3, 1, 3, 4, 1}
Output: {1,  3}
Explanation: 1 and 3 are the only common elements and we need to print only one occurrence of common elements
Input: a[] = {1, 1, 1},  b[] = {1, 1, 1, 1, 1}
Output: {1}
Explanation: 1 is the only common element present in both the arrays.
Input: a[] = {1, 2, 3},  b[] = {4, 5, 6}
Output: {}
Explanation: No common element in both the arrays.
Your Task is : Note you have to create class name as Intersection with two methods 
void setArray(int a[],int b[]): this function is used for accept two array as parameter 
Int [] getIntersection(): this function can find the intersection of array and return it.*/

class Intersection {
    private int[] arrayA;
    private int[] arrayB;

    // Method to set arrays
    void setArray(int a[], int b[]) {
        arrayA = a;
        arrayB = b;
    }

    // Method to find the intersection of the two arrays
    int[] getIntersection() {
        // Step 1: Find unique elements in each array
        int[] uniqueA = getUniqueElements(arrayA);//remove duplicate from input array
        int[] uniqueB = getUniqueElements(arrayB);

        // Step 2: Find common elements
        int[] tempResult = new int[Math.min(uniqueA.length, uniqueB.length)];
        int index = 0;

        for (int i = 0; i < uniqueA.length; i++) {
            for (int j = 0; j < uniqueB.length; j++) {
                if (uniqueA[i] == uniqueB[j]) {
                    tempResult[index++] = uniqueA[i];
                    break; // Avoid counting duplicates
                }
            }
        }

        // Step 3: Copy the result to a properly sized array
        int[] result = new int[index];
        for (int i = 0; i < index; i++) {
            result[i] = tempResult[i];
        }

        return result;
    }

    // Helper method to get unique elements from an array
    private int[] getUniqueElements(int[] arr) {   // remove duplicate array
        int n = arr.length;
        int[] temp = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            boolean isUnique = true;
            for (int j = 0; j < count; j++) {
                if (arr[i] == temp[j]) {
                    isUnique = false;
                    break;
                }
            }
            if (isUnique) {
                temp[count++] = arr[i];
            }
        }

        int[] unique = new int[count];
        for (int i = 0; i < count; i++) {
            unique[i] = temp[i];
        }

        return unique;
    }

    // Main method for testing
    public static void main(String[] args) {
        Intersection obj = new Intersection();

        int[] a1 = {1, 2, 1, 3, 1};
        int[] b1 = {3, 1, 3, 4, 1};
        obj.setArray(a1, b1);
        int[] result1 = obj.getIntersection();
        printArray(result1 );

        int[] a2 = {1, 1, 1};
        int[] b2 = {1, 1, 1, 1, 1};
        obj.setArray(a2, b2);
        int[] result2 = obj.getIntersection();
        printArray(result2 );

        int[] a3 = {1, 2, 3};
        int[] b3 = {4, 5, 6};
        obj.setArray(a3, b3);
        int[] result3 = obj.getIntersection();
        printArray(result3 );
    }

    // Helper method to print arrays
    static void printArray(int[] arr) {
        System.out.print("{ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }
}
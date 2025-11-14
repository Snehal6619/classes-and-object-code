
//Given two arrays, our task is to find their common elements. 
//Input:  Array1 = [“a”, “b”, “c”, “d”, “e”, “f”], 
//            Array2 = [“b”, “d”, “e”, “h”, “g”, “c”]
//Output: [b, c, d, e]

//by only using inmain method
/* public class ArrayCommonElements{
    public static void main(String[] x) {
        String[] array1 = {"a", "b", "c", "d", "e", "f"};
        String[] array2 = {"b", "d", "e", "h", "g", "c"};

        String[] result = new String[array1.length];
        int index = 0;
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i]==array2[j]) {
                    result[index++] = array1[i]; // Store common element
                    break; // Stop checking after first match
                }
            }
        }

        // Print the common elements
	System.out.println("Comman element");
        System.out.print("[");
        for (int i = 0; i < index; i++) {
            System.out.print(result[i]);
        }
        System.out.println("]");
    }
} */
/* You have to create class names s FindCommonElements with following methods 
void setArray(int a[],int b[]); this function can accept two array as parameter 
Int [] getCommonElements(): you have to create a new third array and find the common element and return it. */

class CmArray {
    String result[] = new String[10]; // Array to store common elements
    void setArr(String array1[], String array2[]) { 
        int index = 0;
        for (int i = 0; i < array1.length; i++) {
            for (int j = 0; j < array2.length; j++) {
                if (array1[i].equals(array2[j])) {     // Use equals() for string comparison
                    result[index++] = array1[i];       // Store common element
                    break;                             // Stop checking after first match
                }
            }
        }
    }

    String[] getCommonElements() {
        return result;
    }
}

public class ArrayCommonElements {
    public static void main(String[] x) {
        CmArray a = new CmArray();
        String[] array1 = {"a", "b", "c", "d", "e", "f"};
        String[] array2 = {"b", "d", "e", "h", "g", "c"};

        a.setArr(array1, array2);
        String[] res = a.getCommonElements(); 

        // Print the result correctly
        System.out.print("[");
        for (int i = 0; i < res.length; i++) {
                System.out.print(res[i]);
        }
        System.out.print("]");
    }
}
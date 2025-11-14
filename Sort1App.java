/*Q3. Given two sorted arrays, the task is to merge them in a sorted manner.
Examples: 
Input: arr1[] = { 1, 3, 4, 5}, arr2[] = {2, 4, 6, 8} 
Output: arr3[] = {1, 2, 3, 4, 4, 5, 6, 8}

Input: arr1[] = { 5, 8, 9}, arr2[] = {4, 7, 8} 
Output: arr3[] = {4, 5, 7, 8, 8, 9} 

Your Task: you have to create class name as MergeSort with constructor and methods 
MergeSort(int a[],int []): this function is used for accept two array as parameter 
int[] getMergedArray(): this function is used for return merged array */

import java.util.*;
class MergeSort{
int a[],b[],c[];
int m,n;
void merge(int a[],int b[])
{
n=a.length;
m=b.length;
c=new int[n+m];
//copy First array in c
for(int i=0;i<n;i++)
{
c[i]=a[i];
}
//copy copy array in c
for(int i=0;i<n;i++)
{
c[n+i]=b[i];
}
//sorting elements
int temp;
for(int i=0;i<c.length-1;i++)
{
for(int j=i;j<c.length;j++)
{
if(c[i]>c[j])
{
temp=c[i];
c[i]=c[j];
c[j]=temp;
}
}
}
}
int  []getarr()
 {
        return c;
}
}
public class Sort1App{
public static void main(String x[])
{
  MergeSort o=new MergeSort();
 int a[] = { 1, 3, 4, 5};
 int b[] = { 2, 4, 6, 8};
 o.merge(a,b);
 int ar[]=o.getarr();
 for(int i=0;i<ar.length;i++)
 {
 System.out.print(" "+ar[i]);
 }
}
}
package com.mayank.JavaArray;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        System.out.println(arr[1]); // accessing the value by using index of an Array.

        /* Display even numbers from array. */

        int[] even = {11,12,13,14,15,16,17,18,19,20};
        for (int i = 0; i < even.length; i++){
            if (even[i] % 2 == 0){
                System.out.println(even[i]);
            }
        }

        /* Display the sum of the even numbers in Array. */

        int[] num = {11,12,13,14,15,16,17,18,19,20};
        int evenSum = 0;
        for (int j = 0; j < num.length; j++){
            if (num[j] % 2 == 0){
                evenSum += num[j];
            }
            //System.out.println("The sum of even number is --->" + evenSum);
        }
        System.out.println("The sum of even number is ---> " + evenSum);

        /* Display array elements with an index */

        System.out.println("***************************");
        int[] n = {1,2,3,4,5};
        for (int x = 0; x < n.length; x++){
            System.out.println(n[x] + " - "+x);
        }
        System.out.println("---------------------");

        /* check whether element exist in array or not? */
        int[] ele = {1,2,3,4,5,6,7,8,9,10};
        int checkElement = 5;
        boolean flag = false;
        for (int e = 0; e < ele.length; e++){
            if (ele[e] == checkElement){
                flag = true;
                break;
            }
        }
        if (flag == true){
            System.out.println("Element exist");
        }
        else
        {
            System.out.println("Element does not exist.");
        }
        System.out.println("++++++++++++++++++");

        /* Iterate array by using enhanced for loop. */
        int[] ab = {21,31,41,51};
        for(int temp:ab){ // called enhance for loop
            System.out.println(temp);
        }
        System.out.println("=======================");

        /* Copy one array to another array */
        int[] array1 = {1,2,3};
        int[] array2 = new int[array1.length];
        int index = 0;
        for (int y = 0; y < array1.length; y++){
            array2[index] = array1[y];
            index++; // it increases like b1,b2 and so on.
        }
        for (int tmp:array2){
            System.out.println(tmp);
        }
        System.out.println("--------------------");

        /* Sorting Array */
        int[] c = {77,45,89,23,56,90,33};
        Arrays.sort(c);
        for(int t:c){
            System.out.println(t);
        }
    }
}

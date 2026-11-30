package org.example;

import java.util.ArrayList;
import java.util.Collections;

public class AddingTwoArray {
    public static void main(String[] args) {
        int[] arr = {3,5,3,9};
        int[] arr2 = {9,7,5};

        ArrayList<Integer> list = addTwoNumbers(arr, arr2);
        System.out.println(list);

    }
    public static ArrayList<Integer> addTwoNumbers(int[] arr1 ,int[] arr2){
        ArrayList<Integer> result = new ArrayList<>();

        int i = arr1.length-1;
        int j = arr2.length-1;
        int carry = 0;

        while(i >= 0 || j >= 0 || carry > 0){
            int sum  = carry;
            if(i>=0){
                sum+=arr1[i];
                i--;
            }
            if(j>=0){
                sum+=arr2[j];
                j--;
            }

            result.add(sum%10);
            carry = sum/10;

        }

        Collections.reverse(result);

        return result;
    }
}

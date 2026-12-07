package org.example;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr= {8,4,1,9,-3,6,5};
        int target = 9;

        boolean ans = Sort(arr,target);
        System.out.println(ans);
    }
    public  static Boolean Sort(int[] arr,int target){
        Arrays.sort(arr);

        int i = 0;
        int j = arr.length-1;

        while(i<j){

            if(arr[i] + arr[j]  == target)  return true;
            else if(arr[i] + arr[j] < target )  i++;
            else if(arr[i] + arr[j] > target) j-- ;
        }

        return false;
    }
    }


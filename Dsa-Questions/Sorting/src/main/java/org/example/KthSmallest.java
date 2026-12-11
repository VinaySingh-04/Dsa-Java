package org.example;

import java.util.Arrays;

public class KthSmallest {
    public static void main(String[] args) {
        int[] arr = {7,10,4,3,20,15};
        int k = 3;

        int ans = kthSmallest(arr,k);
        System.out.println(ans);
    }
    public static int kthSmallest2(int[] arr, int k) {
        Arrays.sort(arr);
        return arr[k-1];
    }

    public static int kthSmallest(int[] arr, int k) {

        if (k <= 0 || k > arr.length) {
            return -1;
        }

        for(int i = 0; i < k; i++){
            int min =Integer.MAX_VALUE;
            int minIndex = -1;
            for(int j = i; j < arr.length; j++){
                if(arr[j] < min){
                    min = arr[j];
                    minIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }

        return arr[k-1];
    }
}


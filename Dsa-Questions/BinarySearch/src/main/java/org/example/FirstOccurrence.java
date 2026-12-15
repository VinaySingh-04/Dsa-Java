package org.example;

import java.util.ArrayList;

public class FirstOccurrence {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 5, 5, 5, 67, 123, 125};
        int target = 5;

        int ans = find(arr,target);
        System.out.println(ans);
    }

    public static int find(int[] arr, int x) {

        int start = 0;
        int end = arr.length - 1;
        int first = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (x < arr[mid]) {
                end = mid - 1;
            } else if (x > arr[mid]) {
                start = mid + 1;
            } else {
                first = mid;
                end = mid - 1;
            }
        }
        return first;
    }

}



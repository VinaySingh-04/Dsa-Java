package org.example;

import java.util.ArrayList;

public class FirstAndLastOccurrence {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 5, 5, 5, 67, 123, 125};
        int target = 5;

        ArrayList<Integer> ans = find(arr,target);
        System.out.println(ans);

    }
    public static ArrayList<Integer> find(int[] arr, int x) {
        ArrayList<Integer> result = new ArrayList<>();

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

        int starting = 0;
        int ending = arr.length - 1;


        int last = -1;

        while (starting <= ending) {
            int mid = starting + (ending - starting) / 2;
            if (x < arr[mid]) {
                ending = mid - 1;
            } else if (x > arr[mid]) {
                starting = mid + 1;
            } else {
                last = mid;
                starting = mid + 1;
            }
        }

        result.add(first);
        result.add(last);
        return result;
    }
}



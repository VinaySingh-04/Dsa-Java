package org.example;

public class FloorInSortedArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int target = 5;
        int ans = findFloor(arr,target);

        System.out.println(ans);

    }
    public static int findFloor(int[] arr, int x) {
        int start = 0;
        int end = arr.length - 1;

        int index = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] > x) {
                end = mid - 1;
            } else {
                index = mid;
                start = mid + 1;
            }
        }

        return index;
    }
}

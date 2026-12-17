package org.example;

public class PeakInMountainArray {
    public static void main(String[] args) {
        int[] arr = {0,1,2,3,4,3,2,1,0};

        int ans = find(arr);
        System.out.println(ans);
    }

    public static int find(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1]){
                return mid;
            }else if(arr[mid] > arr[mid-1] && arr[mid] < arr[mid+1]){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }

        return -1;
    }
}

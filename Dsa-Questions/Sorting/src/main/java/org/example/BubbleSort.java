package org.example;


public class BubbleSort {
    public static void main( String[] args ) {

        int[] arr = {3,5,1,4,2,0};
        bubbleSort(arr);
        for(int ans : arr){
            System.out.print(ans +" ");
        }
    }
    public static void bubbleSort(int[] arr) {
        boolean isSorted = true;
        int n = arr.length;
        for(int i = 0;i<n-1;i++){
            for(int j = 0;j<n-1-i;j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    isSorted = false;
                }
            }

            if(isSorted == true){
                break;
            }
        }
    }
}

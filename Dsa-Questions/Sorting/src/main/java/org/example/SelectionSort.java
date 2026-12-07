package org.example;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {8,4,1,9,-3,6,5};
         selectionSort(arr);

         for (int i : arr) {
             System.out.print(i +" ");
         }

        }
        public static void selectionSort(int[] arr){
            int n = arr.length;
            for (int i = 0; i < n-1; i++) {
                int min = Integer.MAX_VALUE;
                int index = -1;

                for (int j = i; j < n; j++) {
                    if (arr[j] < min) {
                        min = arr[j];
                        index = j;
                    }
                }

                int temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;
            }
        }
}

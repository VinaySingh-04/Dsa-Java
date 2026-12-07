package org.example;

public class selectionSortUsingLargestElement {
    public static void main(String[] args) {
        int[] arr= {8,4,1,9,-3,6,5};

        selectionSort(arr);

        for (int ans : arr){
                System.out.print(ans +" ");
            }
    }

    public static void selectionSort(int[] arr){
        int n = arr.length;

        for(int i=n-1;i>=0;i--){
            int max =Integer.MIN_VALUE;
            int index = -1;
            for(int j=0;j<=i;j++){
                if(arr[j]>max){
                    max=arr[j];
                    index=j;
                }
            }

            int temp = arr[index];
            arr[index]=arr[i];
            arr[i]=temp;
        }
    }
}

package org.example;

public class MergeTwoSortedArrayInASingleArray {
    public static void main(String[] args) {

        int[] a = {2, 5, 6, 9};
        int[] b = {1, 3, 4, 5, 10, 11};

        int[] c = new int[a.length + b.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {

            if (a[i] < b[j]) {
                c[k] = a[i];
                k++;
                i++;
            } else {
                c[k] = b[j];
                k++;
                j++;
            }
        }

        while (j < b.length) {
            c[k] = b[j];
            k++;
            j++;
        }


        while (i < a.length) {
            c[k] = a[i];
            k++;
            i++;
        }

        for (int ans : c) {
            System.out.print(ans + " ");
        }
    }
}
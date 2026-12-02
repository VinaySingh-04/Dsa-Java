package org.example;

public class MergeThreeSortedArrayInASingleArray {
    public static void main(String[] args) {
        int[] a ={2,4,8,10,12,14,17,21};
        int[] b ={1,3,5,7,13,15};
        int[] c = {5,6,9,11,16,18,20,22};
        int[] d = new int[a.length+b.length+c.length];

        int i = 0;
        int j = 0;
        int k = 0;
        int l = 0;

        while(i < a.length && j < b.length) {
            if(a[i] <= b[j]) {
                d[l] = a[i];
                i++;
            } else {
                d[l] = b[j];
                j++;
            }
            l++;
        }

        while(i < a.length && k < c.length) {
            if(a[i] <= c[k]) {
                d[l] = a[i];
                i++;
            } else {
                d[l] = c[k];
                k++;
            }
            l++;
        }

        while(i<a.length){
            d[l] = a[i];
            l++;
            i++;
        }
        while(j<b.length){
            d[l] = b[j];
            l++;
            j++;
        }
        while(k<c.length){
            d[l] = c[k];
            l++;
            k++;
        }


        for (int ans : d) {
            System.out.print(ans +" ");
        }
    }
}

package org.example;


import java.util.ArrayList;
import java.util.Arrays;

public class CommonElements {
    public static void main(String[] args) {
     int[] a = {3,4,2,2,4};
     int[] b = {3,2,2,7};
     ArrayList<Integer> list = commonElements(a,b);
     System.out.println(list);

    }

    public static ArrayList<Integer> commonElements(int a[], int b[]) {

        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i<a.length && j<b.length){
            if(a[i] == b[j]){
                ans.add(a[i]);
                i++;
                j++;
            }
            else if(a[i] < b[j]){
                i++;
            }else{
                j++;
            }
        }

        return ans;
    }

}

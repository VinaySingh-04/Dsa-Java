package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class UnionOfTwoSortedArrays {
    public static void main(String[] args) {
        int[] a = {1,2,3,4,5};
        int[] b = {1,2,3,6,7};


        ArrayList<Integer> list = commonElements(a,b);
        System.out.println(list);

    }

    public static ArrayList<Integer> commonElements(int a[], int b[]) {


        ArrayList<Integer> ans = new ArrayList<>();

        int i = 0;
        int j = 0;

        while(i<a.length && j<b.length){
            if(a[i] == b[j]){
               if(ans.isEmpty() || ans.get(ans.size() -1 ) != a[i]) {
                    ans.add(a[i]);
               }
                i++;
                j++;
            }
            else if(a[i] < b[j]){
                if(ans.isEmpty() || ans.get(ans.size() -1 ) != a[i]) {
                    ans.add(a[i]);
                }
                i++;
            }else{
                if(ans.isEmpty() || ans.get(ans.size() -1 ) != b[j]) {
                    ans.add(b[j]);
                }
                j++;
            }
        }

        while(i<a.length){
            if(ans.isEmpty() || ans.get(ans.size() -1 ) != a[i]) {
                ans.add(a[i]);
            }
            i++;
        }
        while(j<b.length){
            if(ans.isEmpty() || ans.get(ans.size() -1 ) != b[j]) {
                ans.add(b[j]);
            }
            j++;
        }


        return ans;
    }

}

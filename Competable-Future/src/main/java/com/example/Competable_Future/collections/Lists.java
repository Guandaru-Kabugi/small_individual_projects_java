package com.example.Competable_Future.collections;


import java.util.ArrayList;
import java.util.Iterator;

public class Lists {

    public void arrayList(){
        ArrayList<String> al = new ArrayList<>();
        al.add("James");
        al.add("John");
        for (String s : al) {
            System.out.println(s);
        }
    }
    public void pyramidPattern(int n){
        for(int i=0;i<n;i++){ //row. first loop
            for(int j=n-i;j>1;j--){ // we add spaces, eg, when n is 5, we add 5 spaces before the start in the inner loop
                System.out.print(" ");
            }for(int k=0;k<=i;k++){  //we then add the star here and a space to the right
                System.out.print("* ");
            }System.out.println();
        }
    }
}

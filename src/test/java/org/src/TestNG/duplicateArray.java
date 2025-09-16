package org.src.TestNG;

import com.microsoft.schemas.office.visio.x2012.main.SectionType;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class duplicateArray {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,1,4};
        Set<Integer> set= new LinkedHashSet<>();
        for(int i:arr) set.add(i);
        System.out.println(set);

        int[] arr1= {4,1,2,9,3};
        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));
    }


}


package org.src.inheritance;

import io.qameta.allure.Link;

import java.util.ArrayList;
import java.util.*;

public class Array<S> {
    public static void main(String[] args) {
      /*  ArrayList<String> list=new ArrayList<>();//Creating arraylist
        list.add("John");//Adding object in arraylist
        list.add("Peter");
        list.add("Lucy");
        list.add("Johnson");
        list.add("Lucy");
        Iterator i= list.iterator();
        while (i.hasNext()){
            System.out.println(i.next());*/

        LinkedList<String> list1 = new LinkedList<>();
        list1.add("Hello");
        list1.add("hello1");
        list1.add("hello1");
        list1.add("123");
        Iterator i = list1.iterator();
        while (i.hasNext())
            System.out.println(i.next());
    }

}


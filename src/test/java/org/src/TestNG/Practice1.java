package org.src.TestNG;

import java.io.*;

public class Practice1 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

File file = new File(System.getProperty("user.dir")+"/testData/Emp.txt");
        Practice practice = new Practice();
        practice.setEmail("t@ymail.com");
        practice.setId(1000);
        practice.setName("Hello");
        FileOutputStream fileOutputStream= new FileOutputStream(file);
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
        objectOutputStream.writeObject(practice);
        fileOutputStream.close();
        objectOutputStream.close();

        Practice practice2 = null;
        FileInputStream fis1= new FileInputStream(file);
        ObjectInputStream objectInputStream = new ObjectInputStream(fis1);
        practice2 = (Practice) objectInputStream.readObject();
            System.out.println(practice2.getEmail());
            System.out.println(practice2.getName());
            System.out.println(practice2.getId());
            fileOutputStream.close();
            objectOutputStream.close();

    }
}
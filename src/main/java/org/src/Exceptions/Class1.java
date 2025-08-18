package org.src.Exceptions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Class1 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        System.out.println("Program Started");
        int a = 9;
        int b = 0;
        int result;
     /*  File file = new File("C:/Users/Vandana/Downloads/MARS_cheeporivenkatesh_QA.docx");
       FileInputStream fis = new FileInputStream(file);
       System.out.println("Print >>>> " + fis);*/
        try {
            result = a / b;
        } catch (Exception e) {
            // e.printStackTrace();
            System.out.println(e.toString());
            // throw e;

        } finally {
            System.out.println("Finally block");
        }
        System.out.println("Program Completed");
    }
}





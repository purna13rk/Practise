package org.src.TestNG;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadFromExcel {
    public static void main(String[] args) throws IOException {
        File file= new File(System.getProperty("user.dir")+"/testData/EmpD.xlsx");
        //File file = new File(System.getProperty("user.dir")+"/testData/Emp.txt");
        FileInputStream fis= new FileInputStream(file);
        XSSFWorkbook workbook= new XSSFWorkbook(fis);
        XSSFSheet sheet= workbook.getSheet("ABC");
        System.out.println(sheet.getRow(1).getCell(1));
        System.out.println(sheet.getRow(2).getCell(1));

       int rowNumber=0,columnNumber=0;
       for(Row row:sheet){
           System.out.println(row.getCell(0));
           Cell cell = row.getCell(0);
           if (cell.getStringCellValue().equals("")){

           }
       }


    }
}

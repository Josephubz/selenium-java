package practice;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Formatter;

public class readFromExcel {

    public static void main(String[] args) throws IOException {

        DataFormatter formatter = new DataFormatter();
        try(FileInputStream file = new FileInputStream("excelFiles/Login.xlsx");
        XSSFWorkbook workbook = new XSSFWorkbook(file);) {
            XSSFSheet sheet = workbook.getSheet("Login");
            int rowNum = sheet.getLastRowNum();
            int colNum = sheet.getRow(0).getLastCellNum();

            for(int r=0; r<=rowNum; r++) {
                System.out.println();
                XSSFRow rows= sheet.getRow(r);
                if (rows == null) {
                    continue;
                }
                for( int c=0; c<colNum; c++) {
                    String value = formatter.formatCellValue(rows.getCell(c));
                    System.out.print("\t"+value);
                }
            }
        }
    }
}

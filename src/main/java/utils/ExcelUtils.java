package utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public final class ExcelUtils {

    public static FileInputStream fs;
    public static FileOutputStream fos;
    public static XSSFWorkbook wb;
    public static XSSFSheet sheet;
    public static XSSFRow row;
    public static XSSFCell cell;

    private ExcelUtils() {}

    public static int getRowCount(String filePath, String sheetName) throws IOException {
       try(FileInputStream fs = new FileInputStream(filePath);
           XSSFWorkbook wb = new XSSFWorkbook(fs)) {
            sheet = wb.getSheet(sheetName);
            return wb.getSheet(sheetName).getLastRowNum();
       }
    }

}

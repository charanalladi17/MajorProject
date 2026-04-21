package utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.*;

public class ExcelUtil {

    public static String getCellData(int sheetIndex, int rowNum, int colNum) {

        try {
            String excelPath = ConfigReader.getProperty("excelPath");

            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "/" + excelPath);

            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheetAt(sheetIndex);
            XSSFRow row = sheet.getRow(rowNum);
            XSSFCell cell = row.getCell(colNum);

            String value = cell.toString();

            workbook.close();
            fis.close();

            return value;

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Unable to read Excel data");
        }
    }
}

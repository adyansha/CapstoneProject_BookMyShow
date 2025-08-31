package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
//	private static XSSFWorkbook w;
//
//    public static String getCellValue(String filePath, String sheetName, int row, int col) {
//        try {
////            FileInputStream fis = new FileInputStream("src/test/resources/testdata/DataSource.xlsx");
//        	FileInputStream fis = new FileInputStream(filePath);
////            workbook = WorkbookFactory.create(fis);
////            Sheet sheet = workbook.getSheet(sheetName);
//             w=new XSSFWorkbook(fis);
//            XSSFSheet s=w.getSheet(sheetName);   
//            return s.getRow(row).getCell(col).toString();
//        } catch (IOException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
	
	public static Object[][] getTestData(String sheetName) {
        try (FileInputStream fis = new FileInputStream("src/test/resources/testdata/DataSource.xlsx");
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
            Object[][] data = new Object[rowCount - 1][colCount];

            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    if (cell != null) {
                        data[i - 1][j] = cell.toString();
                    } else {
                        data[i - 1][j] = "";
                    }
                }
            }
            return data;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

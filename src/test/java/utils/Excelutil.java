package utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutil {

	public static Object[][] getTestData(){
		
		Object[][] data=null;
		
		try {
			
			FileInputStream file = new FileInputStream("src/test/resources/testdata/ProductData.xlsx");
			
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			
			XSSFSheet sheet = workbook.getSheet("Sheet1");
			
			int rows = sheet.getPhysicalNumberOfRows();
			int cols = sheet.getRow(0).getPhysicalNumberOfCells();
			
			data = new Object[rows - 1][cols];
			
			for(int i=1;i<rows;i++) {
				
				for(int j=0;j<cols;j++) {
					
					data[i-1][j]= sheet.getRow(i).getCell(j).getStringCellValue();
				}
			}
			
			workbook.close();
					
		}catch(Exception e) {
			
			e.printStackTrace();
		}
		
		return data;
	}
}

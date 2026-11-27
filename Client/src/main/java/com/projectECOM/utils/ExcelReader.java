package com.projectECOM.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {
	
	private Workbook workbook;
	private String filePath;
	
	public ExcelReader(String filePath) {
		this.filePath = filePath;
		
		try (FileInputStream fis = new FileInputStream(this.filePath)){
				this.workbook = WorkbookFactory.create(fis);		
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public int getRowCount(String sheetname) {
		Sheet sheet = workbook.getSheet(sheetname);
		return (sheet == null) ? 0:sheet.getLastRowNum()+1;
	}
	
	public String getCellData(String sheetname, int rowNo, int cellNo) {
		try {
		Sheet sheet = workbook.getSheet(sheetname);
		if (sheet == null) return "";
		Row row = sheet.getRow(rowNo);
		if (row == null) return "";
		Cell cell = row.getCell(cellNo);
		if (cell == null) return "";
		
		DataFormatter formatter = new DataFormatter();
		return formatter.formatCellValue(cell);
		}
		catch(Exception e) {
			return "";
		}
	}
	
	public Object[][] getSheetData(String sheetname) {
		
		Sheet sheet = workbook.getSheet(sheetname);
		int row = sheet.getLastRowNum();
		int column = sheet.getRow(row).getLastCellNum();

		Object data[][] = new Object[row][column];
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				data[i][j] = getCellData(sheetname, i+1, j);
			}
		}
		return data;
	}
	
    public List<Map<String, String>> getSheetDataAsMap(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        List<Map<String, String>> dataList = new ArrayList<>();
        Row headerRow = sheet.getRow(0);
        int totalRows = getRowCount(sheetName);
        int totalCols = headerRow.getLastCellNum();

        for (int i = 1; i < totalRows; i++) { // Start from row 1 to skip header
            Map<String, String> rowMap = new LinkedHashMap<>();
            for (int j = 0; j < totalCols; j++) {
                String columnName = getCellData(sheetName, 0, j);
                String cellValue = getCellData(sheetName, i, j);
                rowMap.put(columnName, cellValue);
            }
            dataList.add(rowMap);
        }
        return dataList;
    }
	
	
}
	

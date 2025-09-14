package com.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelReadData {

static Filereadermanager fileReader;
	
	public static void readparticulardata() {
			
		try {
			File file = new File("C:\\Users\\PARKING\\eclipse-workspace\\MavenProject\\src\\test\\resources\\DDT testfile.xlsx");
				
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("DATA");
			Row row = sheet.getRow(3);
			Cell cell = row.getCell(1);
			DataFormatter dataFormat = new DataFormatter();
			String Data = dataFormat.formatCellValue(cell);
			System.out.println(Data);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void readparticularRowMultiCellData() {
		
		try {
			File file = new File("C:\\Users\\PARKING\\eclipse-workspace\\MavenProject\\src\\test\\resources\\DDT testfile.xlsx");
			
			Workbook book = new XSSFWorkbook(file);
			org.apache.poi.ss.usermodel.Sheet sheet = book.getSheet("DATA");
			Row row = sheet.getRow(2);
			short lastCellNum = row.getLastCellNum();
			System.out.println("Total Cell No:"+lastCellNum);
			
			for (int j=0; j<row.getLastCellNum(); j++) {
			org.apache.poi.ss.usermodel.Cell cell =	row.getCell(j);
			DataFormatter dataFormat = new DataFormatter();
			String Data = dataFormat.formatCellValue(cell);
			System.out.println(Data);
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void getAllData() {
		
		try {
			File file = new File("C:\\Users\\PARKING\\eclipse-workspace\\MavenProject\\src\\test\\resources\\DDT testfile.xlsx");
			
			Workbook book = new XSSFWorkbook(file);
			org.apache.poi.ss.usermodel.Sheet sheet = book.getSheet("DATA");
			int lastRowNum = sheet.getLastRowNum();
			System.out.println("Total Row No:"+lastRowNum);
			
			for (int i=1; i<=lastRowNum; i++) {
			Row row = sheet.getRow(i);
			short lastCellNum = row.getLastCellNum();
			System.out.println("Total Row No:"+lastCellNum);
			
			for (int j=0; j<=lastCellNum; j++) {
			org.apache.poi.ss.usermodel.Cell cell =	row.getCell(j);
			DataFormatter dataFormat = new DataFormatter();
			String Data = dataFormat.formatCellValue(cell);
			System.out.println(Data);
		}
		} 
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static String readParticularCelldata(int rowValue, int columnValue) {
		String data = null;
		
		try {
			File file = new File("C:\\Users\\PARKING\\eclipse-workspace\\MavenProject\\src\\test\\resources\\DDT testfile.xlsx");
				
			Workbook book = new XSSFWorkbook(file);
			org.apache.poi.ss.usermodel.Sheet sheet = book.getSheet("DATA");
			Row row = sheet.getRow(rowValue);
			org.apache.poi.ss.usermodel.Cell cell = row.getCell(columnValue);
			DataFormatter dataFormat = new DataFormatter();
			String Data = dataFormat.formatCellValue(cell);
			System.out.println(Data);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
	
	public static void excelDataWrite() {
		
		try {
			File file = new File("C:\\Users\\PARKING\\eclipse-workspace\\MavenProject\\src\\test\\resources\\DDT testfile.xlsx");
			
			FileInputStream fileInputStream = new FileInputStream(file);
				
			Workbook book = new XSSFWorkbook(fileInputStream );
			org.apache.poi.ss.usermodel.Sheet sheet = book.createSheet("Relatives");
			Row row = sheet.createRow(0);
			org.apache.poi.ss.usermodel.Cell cell = row.createCell(0);
			cell.setCellValue("Rose");

			FileOutputStream fos = new FileOutputStream(file);
			
			book.write(fos);
			System.out.println("File created");
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args){
readparticulardata();	
//readparticularRowMultiCellData();
//getAllData();
//readParticularCelldata(0, 2);
//excelDataWrite();
}
}

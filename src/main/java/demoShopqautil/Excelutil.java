package demoShopqautil;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constants.ApplicationConstantsExcel;

public class Excelutil implements ApplicationConstantsExcel {
	private static FileInputStream fis;
	private static XSSFWorkbook book;
	private static XSSFSheet sheet;
	
	
	public static void loadExcel(String execlpath,String sheetName) throws IOException
	{
		fis = new FileInputStream(excelpath);
		book=new  XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
	}
	
	public static String getCellData(int rowNum,int cellNum)
	{
		XSSFRow  row = sheet.getRow(rowNum);
		XSSFCell cell = row.getCell(cellNum);
		return cell.getStringCellValue();
	}
	public static int getLastRow()
	{
		return sheet.getLastRowNum();		
	}
	
	public static int getLastCell(int rowNum)
	{
		XSSFRow row = sheet.getRow(rowNum);
		return row.getLastCellNum();
	}
	
	public static void closeExcel() throws IOException
	{
		book.close();
		fis.close();
	}
	}

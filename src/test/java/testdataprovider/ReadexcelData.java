package testdataprovider;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import constants.ApplicationConstantsExcel;
import demoShopqautil.Excelutil;

public class ReadexcelData implements ApplicationConstantsExcel {
	
	@DataProvider(name="registerdata") 
	public String[][] registerData() throws IOException{
		Excelutil.loadExcel(excelpath, excelSheet);
		
		int rows = Excelutil.getLastRow();
		int cells = Excelutil.getLastCell(0);
		
		String [][] data = new String [rows+1][cells]; 
		
		for (int r=0; r<=rows; r++) {
			for(int c=0;  c <cells; c++)
			{
				data[r][c] =Excelutil.getCellData(r, c);
			}
		}
		Excelutil.closeExcel(); 
		return data;
	}
	
	

}

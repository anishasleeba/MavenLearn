package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtility {
	
	static FileInputStream f;//to get details from the file
	static XSSFWorkbook wb;//to get details from the workbook to build the class
	static XSSFSheet   sh; //to get details from the sheet
	
	
	public static String getStringData(int a,int b,String sheet) throws IOException  
	{
		
		f=new FileInputStream(Constant.TESTDATAFILE );//load the file
		wb= new XSSFWorkbook(f);//workbook   here it expects inputstream not url or path hence we are using fileinputstream
		sh=wb.getSheet(sheet); //sheet
		XSSFRow r =sh.getRow(a);//to get details from the row
		XSSFCell c = r.getCell(b);//to get details from the cell
		return c.getStringCellValue();//to get details from the string value
	}

	public static String getIntegerData(int a,int b, String sheet) throws IOException  
	{	
		f=new FileInputStream(Constant.TESTDATAFILE );
		wb= new XSSFWorkbook(f);//workbook
		sh=wb.getSheet(sheet); //sheet
		XSSFRow r =sh.getRow(a);//to get details from the row
		XSSFCell c = r.getCell(b);//to get details from the cell
		int x=(int)c.getNumericCellValue();// 
		return String.valueOf(x); //to get details from the string value
	}
	
	public static String getFloatData(int a,int b, String sheet) throws IOException  
	{
		f=new FileInputStream(Constant.TESTDATAFILE );
		wb= new XSSFWorkbook(f);//workbook
		sh=wb.getSheet(sheet); //sheet
		XSSFRow r =sh.getRow(a);//to get details from the row
		XSSFCell c = r.getCell(b);//to get details from the cell
		float x=(float)c.getNumericCellValue();
		return String.valueOf(x); //to get details from the string value
	}

}

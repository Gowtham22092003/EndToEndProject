package TestScripts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {
	
	
	public FileInputStream fi;
	
	public FileOutputStream fo;
	
	public XSSFWorkbook workbook;
	
	public XSSFSheet sheet;
	
	public XSSFRow row;
	
	public XSSFCell cell;

	public String path;
	
	 XLUtility(String path){
		this.path=path;
		
	}
	
	
	public int getRowcount(String sheetName) throws IOException {
		
			fi=new FileInputStream(path);
			workbook=new XSSFWorkbook(fi);
			sheet=workbook.getSheet("sheet1");
			
			int rowcount=sheet.getLastRowNum();
			
			workbook.close();
			
			fi.close();
			return rowcount;
		
	}

	
	public int getCellcount(String sheetName, int rownum) throws IOException {
		
		
		fi=new FileInputStream(path);// file will be open into FIO
							
		workbook=new XSSFWorkbook(fi);//that file get workbook
		sheet=workbook.getSheet(sheetName);//that workbook get sheet
		row=sheet.getRow(rownum);// that sheet get the row
			
		int cellcount=row.getLastCellNum(); // that row get the cell
		
		return cellcount;
	}
	
	public String getCellData(String sheetNmae, int rownum, int colnum) throws IOException {
		
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetNmae);
		row =sheet.getRow(rownum);
		cell= row.getCell(colnum);
		
		DataFormatter formatter=new DataFormatter();
		
		String data;
		
		try {
			data=formatter.formatCellValue(cell);
		}
		catch(Exception e) {
			
			data="";
			
		}
		
		workbook.close();
		fi.close();
		
		
		return data;
	}


	
}

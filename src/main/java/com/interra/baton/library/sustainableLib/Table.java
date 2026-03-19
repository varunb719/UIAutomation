package com.interra.baton.library.sustainableLib;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;



public class Table {
	
	private List<WebElement> rowList = null;
	
	//Class constructor declared here
	public Table(WebElement tableObj) {
		this.tableObj = tableObj;
		this.objBrowser = Browser.getBrowserInstance();
		this.objTLM = this.objBrowser.getTLMObject();
		this.objElementParser = ElementParser.accessParser();
		this.rowList = this.tableObj.findElements(By.tagName("tr"));
		
	}

	/*********************************************************
	This function is going to check whether a header is present 
	or not for a table.If header is available then it returns True, 
	otherwise returns False.
	***********************************************************/
		
	
	public final WebElement getRowInstance(int row) {
		return this.rowList.get(row);
	}
	
	public final WebElement getCellInstance(int row, int col) {
		return this.isRowHeaderPresent(this.rowList.get(row)) ? this.rowList.get(row).findElements(By.tagName("th")).get(col) : this.rowList.get(row).findElements(By.tagName("td")).get(col); 
		
	}
	
	public final Boolean isRowPresent() {
		return this.rowList.isEmpty() ? false : true ;
	}

	public final Boolean isHeaderPresent() {
		boolean headerCheck = false;
		for(WebElement curElem : this.objElementParser.getListOfDescendantElements(this.tableObj)) {
			if(curElem.getTagName().equals("th")) {
				headerCheck = true;
				break;
			}
		}
		return  headerCheck;
	}
	
	private final boolean isRowHeaderPresent(WebElement obj) {
		boolean hasRowHeader = false;
		for(WebElement curElem : this.objElementParser.getListOfDescendantElements(obj)) {
			if(curElem.getTagName().equals("tr")) {
				hasRowHeader = false;
				continue;
			}
			else if(curElem.getTagName().equals("th")) {
				hasRowHeader = true;
				break;
			}
			else {
				hasRowHeader = false;
				break;
			}
		}
		return hasRowHeader;
	}

	/*********************************************************
	This function is going to return the total number of rows of a  
	table.
	***********************************************************/	

	
	public final Integer getRowCount(){
		return this.rowList.size();
	}

	/************************************************************
	This function is going to return the total number of columns 
	of a given row for a table, according to the inherent nature,
	of the Selenium 2.0 technology.
	
	Arguments to be passed : 
	
	rowValFromPassedTable = nth row of table for which we 
	want to get total number of columns.   
	*************************************************************/	
		
	public final Integer getColCountOfRow(int rowValFromPassedTable) {
		List<WebElement> colList = null;
		int colCount = -1;
		WebElement rowObj = this.rowList.get(rowValFromPassedTable);
		
		if(this.isRowHeaderPresent(rowObj)) {
			colList = rowObj.findElements(By.tagName("th"));
			colCount = colList.size();
		}
		else {
			colList = rowObj.findElements(By.tagName("td"));
			colCount = colList.size();
		}
		return colCount;
	}
	
	
	/************************************************************
	This function is going to return the total number of columns 
	of a given row for a table, against to the inherent nature,
	of the Selenium 2.0 technology and similar to Baton framework.
	
	Arguments to be passed : 
	
	rowValFromPassedTable = nth row of table for which we 
	want to get total number of columns.   
	*************************************************************/	
		
	public final Integer getColCountOfRow(int rowValFromPassedTable, String custom) {
		List<WebElement> colList = null;
		int colCount = -1;
		if(custom.equals("custom")) {
			WebElement rowObj = this.rowList.get(rowValFromPassedTable);
			if(this.isRowHeaderPresent(rowObj)) {
				
				// Same can be done like getElementObjListOfCell()
				// using ElementParser.
				
				colList = rowObj.findElements(By.xpath("child::*")); 
				colCount = colList.size();                       
			}
			else {
				colList = rowObj.findElements(By.xpath("child::*"));
				colCount = colList.size();
			}
		}
		return colCount;
	}


	/************************************************************
	This function is going to return the text of cell using row and 
	column of a table.
	
	Arguments to be passed : 
	
	rowValFromPassedTable = nth row of table 
	colValFromPassedTable = nth col of table
	*************************************************************/	

	public final String getTextOfCell(int rowValFromPassedTable, int colValFromPassedTable) {
		try {
			List<WebElement> rowList = this.tableObj.findElements(By.tagName("tr"));
			List<WebElement> colList = rowList.get(rowValFromPassedTable).findElements(By.tagName("td"));
			return colList.get(colValFromPassedTable).getText();
		}
		catch(Exception e) {
			this.objTLM.addReport("Exception occured ["+e.getMessage()+"] ", 1, "EQ", 0, 1);
			return "null";
		}
	}

	public final String getHeaderText(int colValFromPassedTable) {
		String headerText = "";
		try {
			List<WebElement> rowList = this.tableObj.findElements(By.tagName("tr"));
			List<WebElement> colList = rowList.get(0).findElements(By.tagName("th"));
			headerText = colList.get(colValFromPassedTable).getText();
			this.objBrowser.objTLM.addReport("Checking header found or not [" + headerText + "].", 1, "EQ", 1 ,1);
			return headerText;
		}
		catch(Exception e) {
			this.objTLM.addReport("Exception occured ["+e.getMessage()+"] ", 1);
			return "null";
		}
	}	
	/************************************************************
	This function is going to return the object list of cell using 
	row and column of a table. 
	 
	Arguments to be passed : 
	
	rowValFromPassedTable = nth row of table 
	colValFromPassedTable = nth col of table
 
	*************************************************************/

	
	
	
	public final List<WebElement> getElementObjListOfCell(int rowValFromPassedTable, int colValFromPassedTable) {
		List<WebElement> colList = null;
		WebElement rowObj = this.rowList.get(rowValFromPassedTable);
		if(this.isRowHeaderPresent(rowObj)) { 
			colList = rowObj.findElements(By.tagName("th"));
		}
		else {
			colList = rowObj.findElements(By.tagName("td"));
		}
		if(!colList.isEmpty()) {
			
			// Same can be done like custom getColCountOfRow().
			
			return this.objElementParser.getListOfDescendantElements(colList.get(colValFromPassedTable));
		}
		else 
			return null;
		
	}
	
	
	
	
	
	
	

	/************************************************************
	This function is going to return the column number depending on 
	the passed header text. 
	
	Arguments to be passed : 
	
	headerText =  the header text that is to be passed to get header
	position. 
	*************************************************************/	

	public final Integer getColIdxOfHeader(String headerText) {
		int headerCount;
		try {
			List<WebElement> headerList = this.tableObj.findElements(By.tagName("th"));
			for(headerCount = 0 ; headerCount < headerList.size() ; ++headerCount) {
				if(headerList.get(headerCount).getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue(headerText)) || headerList.get(headerCount).getText().trim().equals(headerText)) {
					break;
				}
			}
			return headerCount;
		}
		catch(Exception e) {
			this.objTLM.addReport("Exception occured ["+e.getMessage()+"] ", 1, "EQ", 0, 1);
			return -1;
		}
	}

	/************************************************************
	This function is going to return the row number depending on 
	the passed header text and text of cell. 
	
	Arguments to be passed : 
	
	headerText =  the header text that is to be passed to get header
	value. 
	
	textOfRow = text of cell of the intended row.
	*************************************************************/	

	public final Integer getElementRow(String textOfRow , String headerText)  {
		int rowIdx = -1;
		List<WebElement> rowList = null;		
		try {
			rowList = this.tableObj.findElements(By.tagName("tr"));
			rowIdx = (null != headerText)? this.getRowOfElementWithHeader(rowList , headerText , textOfRow) : this.getRowOfElementWithoutHeader(rowList, textOfRow);
			return rowIdx;
		}
		catch(Exception e) {
			this.objTLM.addReport("Exception occured ["+e.getMessage()+"] ", 1, "EQ", 0, 1);
			return -1;
		}
	}
	
	/* -----------------------------------------------------Private method for internal use only--------------------------------------------*/


	/************************************************************
	This function is going to return the row number depending on 
	the passed header text and text of cell. 
	
	It has to be treated as a function which will be used within 
	the class only. 
	
	Arguments to be passed : 
	
	headerText =  the header text that is to be passed to get header
	value. 
	
	textOfRow = text of cell of the intended row.
	
	rowList =  list containing objects of rows
	*************************************************************/	

	private int getRowOfElementWithHeader(List<WebElement> rowList , String headerText , String textOfRow) {
		
		List<WebElement> colList = null;
		int countForRowWithHeader = -1;
		for(countForRowWithHeader = 1 ; countForRowWithHeader < rowList.size() ; ++countForRowWithHeader)
		{
			colList = rowList.get(countForRowWithHeader).findElements(By.tagName("td"));
			if(colList.get(this.getColIdxOfHeader(headerText)).getText().trim().equals(textOfRow.trim())) {
				return countForRowWithHeader;
			}
				
		}
		return -1;
	}

	/************************************************************
	This function is going to return the row number depending on 
	the text of cell. 
	
	It has to be treated as a function which will be used within 
	the class only. 
	
	Arguments to be passed : 
	
	headerText =  the header text that is to be passed to get header
	value. 
	
	rowList =  list containing objects of rows
	*************************************************************/	

	public int getRowOfElementWithoutHeader(List<WebElement> rowList , String textOfRow) {
		List<WebElement> colList = null;
		int countForRowWithoutHeader;
		boolean flag = false;

		countForRowWithoutHeader = this.isHeaderPresent()? 1 : 0;
		while (countForRowWithoutHeader < rowList.size()) {
			colList = rowList.get(countForRowWithoutHeader).findElements(By.tagName("td"));
			for(int colVal = 0 ; colVal < colList.size(); ++colVal) {
				this.objBrowser.delay(.5);	
				if(colList.get(colVal).getText().trim().equalsIgnoreCase(textOfRow.trim())) {					
					flag = true;
					break;
				}
			}
			if(flag) 
				break;
			++countForRowWithoutHeader; 
			
			
		}
		// If flag is never enabled then, no need to use the countForRowWithoutHeader. 
		return flag ? countForRowWithoutHeader : - 1;
	}


	// Local Variables Declaration
	// Object reference variable declared here of other classes 
	private WebElement tableObj;
	private Browser objBrowser;
	private TLM objTLM;
	private ElementParser objElementParser;

	
	
	
}

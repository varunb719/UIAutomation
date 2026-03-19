package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E040 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user can change the project folder of the "
				+ "Checker server using GUI if user have admin right only.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E040");
		attributeMap.put("SVN_REVISION", "63741");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E040(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E40.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Create new directory */	
		String newDir = "d:\\temp3";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			System.out.println("Alredy exist.");
		}else{
			newFile.mkdir();
		}
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("user","user",1);
		Checkers.accessCheckers().gotoCheckerServerPage();
		Browser.getBrowserInstance().delay(3);
		//Click on Required Checker.
		int CheckerCol = 0;
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			try{
//				Table objTable = new Table(elem);
//				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
//				if(CheckerCol>0){
//					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
//							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//						Table TableObj = new Table(elemObj);
//						if(TableObj.getCellInstance(0, CheckerCol).getText().contains(Localchecker + "@9000")){
//							WebUtility.accessWebUtility().clickElement(TableObj.getCellInstance(0, CheckerCol));
//							}
//						}
//					}
//				}catch(Exception e){  }
//			}		
		String Xpath = "//a[contains(text(),'"+Localchecker+"')]";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Clicking on Checker server", 1);
		WebUtility.accessWebUtility().clickElement(ele);
		//Click on Basic setting
		int count,row,col,flag;
		count=row=col=flag=0;
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row-1);
			for(int i =0 ; i<row; i++){
				for(int j =0; j<col; j++){
					if(objTable.getCellInstance(i, j).getText().contains("Project Folders")){
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div",objTable.getCellInstance(i, j));
						for (WebElement e : list){
							TLM.accessTLM().addReport(" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "
						+ e.getAttribute("title").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							flag = 1;
							}
						}
					}
				}
			if(flag == 1)
				break;
			}
		//Click on Drop Down
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
				}
			}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try{
				if(elem.getText().equalsIgnoreCase("Add")){
					this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : project folder of the "
							+ "Checker server using GUI if user have admin right only.", 1, "EQ",0, 1);
					return;
				}
			} catch(Exception e) {
				
			}
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : project folder of the "
				+ "Checker server using GUI if user have admin right only.", 1, "EQ",1, 1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E040.", 1);
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("admin","admin",1);
	}

}




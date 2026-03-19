package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E092 {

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
		attributeMap.put("SCENARIO", "<Verify that changing the allowed core limit from "
				+ "configure multicore setting also change the allowed core limit present inside the checker.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E092,POS_GUI_E002,POS_GUI_E003");
		attributeMap.put("SVN_REVISION", "64185");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E092.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "2");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		//Click on Required Checker.
		
		//a[contains(text(),'192.168.5.132@9000')]
		Browser.getBrowserInstance().delay(20);
		
		WebElement checkerlink = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'"+Localchecker+"@9000')]"));
		WebUtilityNew.accessWebUtilityNew().clickElement(checkerlink);
//		int CheckerCol = 0;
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
					if(objTable.getCellInstance(i, j).getText().equals("Basic Settings")){
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div",objTable.getCellInstance(i, j));
						for (WebElement e : list){
							TLM.accessTLM().addReport(" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "+ e.getAttribute("title").trim() + " .. ",1,"EQ",
									WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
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
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point")
					.equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
				}
		}
		int Flag = 0;
		ElementParser parser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement objForm = parser.getElementObj();
		for (WebElement element: ElementParser.accessParser().getListOfElements("ALL",objForm)){
			try{
				if(null != element.getAttribute("role") && element.getAttribute("role").equals("textbox")){
					if(element.getAttribute("value").equals("2")){
						Flag += 1 ;
						}
					}
				}catch(Exception e){}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : configure multicore setting also change the allowed core limit present inside the checker.", 1, "EQ",Flag, 2);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E092.", 1);
		
	}

}




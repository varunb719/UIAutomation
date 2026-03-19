package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_D003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that �Delete� button successfully removes a local folder from the list.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_D003,POS_GUI_D004");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_D003 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_D003.",	1);
		
		/** Register a Local  location */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Location *", "C:\\");
		map.put("Name *", "Local D Location");
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		Browser.getBrowserInstance().delay(5);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		
		/** Verifying The Content location Registered Successfully */
		int flag=0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int column = objTable1.getColIdxOfHeader("Path");
		for(WebElement tableObj:tableElement){
		Table OBJTable=new Table(tableObj);
		if(OBJTable.getCellInstance(0, column).getText().contains("C:\\")){
			flag=1;   
			break;
			}
		}
		TLM.accessTLM().addReport(" [ Content : Location] : Local Content Location registered Successfully ", 1, "EQ", flag, 1);
		String contentloc[]={map.get("Name *")};
		ContentLoc.accessContentLoc().deleteConLocation(contentloc, 1);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		
		// Now verify that Content Location is Deleted Successfully
//		 elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		wb = elementparser.getElementObj();
//		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
//			Table objTable = new Table(tableElem);
//			if (objTable.getElementRow(map.get("Name *"), null) != -1) {
//				TLM.accessTLM().addReport(" [ ContentLocation | LocalContentLocation  ] : Local Content Location Deleted Successfully  "
//						+map.get("Name")  + " .. ", 1, "EQ", 0, 1);
//				return;
//				}
//			}
//		TLM.accessTLM().addReport(" [ ContentLocation | LocalContentLocation  ] : Local Content Location Deleted Successfully  "
//				+map.get("Name *")  + " .. ", 1, "EQ", 1, 1);
		Browser.getBrowserInstance().delay(5);
        String xp ="//a[contains(text(),'C:\\')]";
		flag = 1;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp)).size()==0)
			flag =0;
		
		TLM.accessTLM().addReport(" [ ContentLocation | LocalContentLocation  ] : Local Content Location Deleted Successfully  "
				+map.get("Name *")  + " .. ", 1, "EQ", flag, 0);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_D003.",1);

	}

}

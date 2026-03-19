package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_A020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that SAN content location registered in mix of capital and small letter would be shown in mix of capital and small letter after registration.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A020");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A020 ..... ", 1);
		  /**Remove the content location "D:" if already present.**/
		String hostname = null;
		try{
			hostname = InetAddress.getLocalHost().getHostName();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Error in finding hostname. ", 1);
		}
		String contentLoc = "D:"+File.separator+" on "+hostname;
 		String[] contentLocArr = {contentLoc };
 		try {
 			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
 		} catch (Exception e) {
 			TLM.accessTLM().addReport("[REPORT | executeTestcase] : D: Location has not been registered initially. ", 1);
 		}
 		Browser.getBrowserInstance().delay(8);
		TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "SanLocation");
		map.put("Location *","D:");
		
		Boolean val = false;
		ContentLoc.accessContentLoc().gotoContentLocationPage();

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			System.out.println("The Value of the element get text is  "+elem.getText());
			if(elem.getText().equals("D:")){
				 val = true;
				}
		}
		if (val) {
			
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_A020 ] : Content location already exists", 1);
		} 
		else {
			ContentLoc.accessContentLoc().select_Content_Location("SAN");
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for (String key : map.keySet()) {
				if ((key.equals("Server Type *") || key.equals("Transfer Type *") || key.equals("Drive Letter *")
						|| key.equals("Account Type *"))) {
					ContentLoc.accessContentLoc().dropdownInRegisterContentLocation(key, map.get(key));
				} else {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit", map.get(key),
							"Forward");
				}
			}
			Browser.getBrowserInstance().getDriverInstance()
					.findElement(By
							.xpath("//div[@role = 'dialog']/descendant-or-self::*[@value='Register' or @data-dojo-attach-point='Register' or text()='Register']"))
					.click();
			Browser.getBrowserInstance().delay(5);
		}
		
		//To check if the content location is registered.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		
		int flag = 0;
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", form)){
			if(elm.getAttribute("class").contains("field-name")){
				if(elm.getText().contains("SanLocation")){
					flag = 1;
					break;
				}
			}
		}
		
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_A020 ] : SAN Content Location Page displayed successfully of mix capital and small letters ........ ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A020 ..... ", 1);
		String[] contentLocArr = { "SanLocation" };
		ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
	}
}
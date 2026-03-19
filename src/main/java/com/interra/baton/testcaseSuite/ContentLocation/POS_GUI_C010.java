package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_C010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap < String, String> map =new TreeMap<String,String>();

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Win Only: Verify that Baton does not save the change login and password "
				+ "unless user click on Save in Edit Shared Location Settings Page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C010");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_C010(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C010.",	1);
		
		/** Now Registering a Shared  Location */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath(); 
		map.put("Location *", path);
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
		Browser.getBrowserInstance().delay(5);
		
		/** Verifying that content location register Successfully */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {					
			Table objTable = new Table(tableElem);		
			if(objTable.getElementRow(map.get("Location *"), null) != -1) {									
				this.objBrowser.objTLM.addReport(" [ REPORT | CONTENT_LOC ] :Location Is Registered And Present On Content Location Page "
						+ map.get("Location *") + " .. ", 1, "EQ", 1, 1);
				break;
				}
		}
		
		// Going to Edit Page
		ContentLoc.accessContentLoc().clickLocationName(map.get("Location *"));
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		
		// Click on Edit button
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(2);
		// Get Default values. 
		String locName = null;
		String location = null;
		String login = null;
		
		ElementParser Defaultparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement Defaultwb = Defaultparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", Defaultwb)) {
			try{
				if(elem.getAttribute("name").equals("locName")){
					locName = elem.getAttribute("value");
					elem.sendKeys("NewName");
					}else if(elem.getAttribute("name").equals("location")){
						location = elem.getAttribute("value");
						elem.sendKeys("\\NewLocation");
						} else if(elem.getAttribute("name").equals("login")){
							login = elem.getAttribute("value");
							elem.sendKeys("NewLogin");
							} 
				}catch(Exception e){}
			}
		
		// Now Getting the default Value 
		Browser.getBrowserInstance().delay(5);
		
		//Again going to Content location
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		ContentLoc.accessContentLoc().clickLocationName(map.get("Location *"));
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		
		// Click on Edit button
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(2);
		
		// Now Getting the default Value
		Browser.getBrowserInstance().delay(5);
		
		// Get Default values. 
		String locName2 = null;
		String location2 = null;
		String login2 = null;
		
		ElementParser Defaultparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement Defaultwb2 = Defaultparser2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", Defaultwb2)) {
			try{
				if(elem.getAttribute("name").equals("locName")){
					locName2 = elem.getAttribute("value");
					}else if(elem.getAttribute("name").equals("location")){
						location2 = elem.getAttribute("value");
						} else if(elem.getAttribute("name").equals("login")){
							login2 = elem.getAttribute("value");
							}
				}catch(Exception e){}
			}
		if(locName.equalsIgnoreCase(locName2) && login.equalsIgnoreCase(login2)){
			TLM.accessTLM().addReport(" [ TestCase | ContentLoc_POS_GUI_C10  ] : Value Is Not Updated In Without Save ", 1, "EQ", 1, 1);
			}else{
				TLM.accessTLM().addReport(" [ TestCase | ContentLoc_POS_GUI_C10  ] : Value Is Not Updated In Without Save ", 1, "EQ", 0, 1);
				}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_C010.",1);
		String[] content= new String[1];
		content[0]=map.get("Location *");
		ContentLoc.accessContentLoc().gotoContentLocationPage();
        ContentLoc.accessContentLoc().deleteConLocation(content, 1);     
	}
}

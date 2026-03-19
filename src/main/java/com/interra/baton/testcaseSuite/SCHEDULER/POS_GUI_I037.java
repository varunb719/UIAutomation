package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I037 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that on clicking Baton ->Task->Schedule, delete a folder after registering the content location and verify that whether the folder has been deleted or not.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I037");
		attributeMap
				.put("SVN_REVISION",
						"64389");
	}

	public POS_GUI_I037(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I37 ..... ",1);
		/** Create new directory */
        String newDir = "D:/temp3";
        File newFile = new File(newDir);
        if(newFile.isDirectory()){
            this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is already exist.", 1);
        }else{
            newFile.mkdir();
        }
        String newNextDir = "D:/temp3/temp4";
        File newNextFile = new File(newNextDir);
        if(newNextFile.isDirectory()){
            this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is already exist.", 1);
        }else{
        	newNextFile.mkdir();
        }
		/** Register a  Local Location **/
		map = new TreeMap<String, String>();
		map.put("Location *","D:/temp3");
		ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		
        /** Go to Folders Page  */
        SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
        Browser.getBrowserInstance().delay(10);
        int flag=0;
        ElementParser elementparser=ElementParser.accessParser().processElementAsForm("EXPLORELOCATION");
        WebElement wb=elementparser.getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("span", wb)){
        	System.out.println(element.getText());
        	if(element.getText().contains("D:\\temp3"))
        	{
        		List<WebElement> preced = ElementParser.accessParser().getListOfPrecedingSiblingElements(element);
        		WebUtility.accessWebUtility().clickElement(preced.get(0));
        	}
        }
        
        for(WebElement element:ElementParser.accessParser().getListOfElements("span", wb)){
        	if(element.getText().equals("temp4")){
        		flag=1;
        		break;
        	}
        }
        this.objBrowser.objTLM.addReport(
				" [ REPORT | SCHEDULER ] :  Folder is Present for Scheduling a file  ............."
						 + " .. ", 1, "EQ", flag, 1);
        
       /** Delete the local Folder */
        try{
        	newNextFile.delete();
        	} catch(Exception e){
        		}
        try{
        	newFile.delete();
        	} catch(Exception e){
        		}
        /**Again checking that Folder is not shown  for Scheduling a file*/
        flag=0;
        SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
        WebElement elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("button", elementparser2)){
        	if(element.getText().equals("Refresh")){
        		element.click();
        		break;
        	}
        }
        Browser.getBrowserInstance().delay(5);
        elementparser=ElementParser.accessParser().processElementAsForm("EXPLORELOCATION");
        wb=elementparser.getElementObj();
        for(WebElement element:ElementParser.accessParser().getListOfElements("span", wb)){
        	if(element.getText().contains("D:\\temp3"))
        	{
        		List<WebElement> preced = ElementParser.accessParser().getListOfPrecedingSiblingElements(element);
        		WebUtility.accessWebUtility().clickElement(preced.get(0));
        	}
        }
        
        for(WebElement element:ElementParser.accessParser().getListOfElements("span", wb)){
        	if(element.getText().equals("temp4")){
        		flag=1;
        		break;
        	}
        }
        this.objBrowser.objTLM.addReport(" [ REPORT | SCHEDULER ] :  Folder is not Present for Scheduling a file.", 1, "EQ",flag, 0);
        
		
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I037.",1);
		String s = "D:\temp3"+" on "+ SuiteUtility.accessSuiteUtility().getSystemName();
		String [] contentLoc={s};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		

	}

}

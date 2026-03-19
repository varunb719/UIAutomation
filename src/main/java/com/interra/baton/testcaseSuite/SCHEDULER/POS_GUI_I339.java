package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I339 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	private WebDriver driver;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a new Column Last scheduled has been added After "
				+ "the file name when user tries to schedule a file via  FOLDERS Tab and sorting will "
				+ "be disabled on the new column Last Scheduled.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I339,POS_GUI_I341");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I339(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I339.", 1);
//		/**  Schedule a file.  */
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//				+ File.separator + "MP3" + File.separator + "Err_Omkara.mp3","Audio Test Plan","null");
//		/**  Wait for completion of file.  */
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Goto Folder Page. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		/** According to 7.2 : Enter File name. **/
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : Clicked on explore registered locations", 1);
                break;
                }
			}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
//				web.clear();
				web.sendKeys(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
						+ File.separator + "MP3" + File.separator + "Err_Omkara.mp3");
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("ALB [Folders::scheduleTask] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		/** Validate : Check Column name. **/
		int result = 0 ;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getText().contains("Last Scheduled") && elem.getAttribute("class") != null 
					&& !elem.getAttribute("class").contains("sortable")){
				result = 1 ;
				break;
				}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Last Scheduled column is present.", 1, "EQ", result, 1);
		
		/** Validate : Check Cell value. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getAttribute("title") != null && elem.getAttribute("title").equals("Click to view report")){
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Clicked on Date and Time.", 1, "EQ", 
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		WebDriver driver =  Browser.getBrowserInstance().getDriverInstance();
		String parentWindow = driver.getWindowHandle();
		Set<String> handles =  driver.getWindowHandles();
		for(String windowHandle  : handles)
		{
			if(!windowHandle.equals(parentWindow))
			{
				driver.switchTo().window(windowHandle);
			}
		}
		int flag = 0;
    	do{
    		int bit = 0 ; 
    		try{
    			for (WebElement element:ElementParser.accessParser().getListOfElements(
    					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    				if(null !=element.getAttribute("data-dojo-attach-point") &&
    						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    					
    					TLM.accessTLM().addReport(" Report : New VR open successfully...", 1,"EQ",1,1);
    					bit = 1;
    					if(bit == 1){
    	    				flag = 5;
    	    			}else {
    	    				flag += 1;
    	    				if(flag == 5){
    	    					TLM.accessTLM().addReport("[REPORT | Testcase] : File not loaded successfully.",1,"EQ",0, 1);
    	    				}
    	    			}
    					Browser.getBrowserInstance().delay(2);
    					break;
    					}
    				}
    			}catch(Exception e){}
    		}while(flag < 5);
    	if(!(driver.getWindowHandle().equals(parentWindow))) {
    		driver.close(); //closing child window
    	}
		driver.switchTo().window(parentWindow); //cntrl to parent window
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I339.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		}
}
package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J122 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can open the control to choose different columns, when there are some tasks exists >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J122");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_J122 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J122.",1);
		
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		
		 ArrayList<String> list=new ArrayList<String>();
		 list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit();
		 if(list.contains("296163103.gxf") ){
		  	 this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed.", 1,"EQ",1,1);
		  	 } else {
		  		 this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".", 1,"EQ",0,1);
		  		 }
		 ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wbc = ConfigureColumnButton.getElementObj();
		 for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			 if(e.getAttribute("title").contains("Configure Columns")){
				 TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on configure button", 1, "EQ",
						 WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(2);
		 WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 List<String> allementlist= new ArrayList<String>();
		 for(WebElement e:ElementParser.accessParser().getListOfElements("ALL", popupelem)){
			 allementlist.add(e.getText());
			 allementlist.add(e.getAttribute("value"));
			 }
		 if(allementlist.contains("Available Columns")&& allementlist.contains("Current Columns") 
				 && allementlist.contains("Apply")&& allementlist.contains("Restore Defaults")
				 && allementlist.contains("Preview Table")){
			 TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : One Pop up Window will open having titled Grid settings. "
			 		+ "It would show two columns namely Available Column and Current Column and three buttons namely Preview table, "
			 		+ "Apply, Restore defaults..�. ...........", 1, "EQ",1, 1);
			 return;
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : One Pop up Window will open having titled Grid settings. "
		 		+ "It would show two columns namely Available Column and Current Column and three buttons namely Preview table, "
		 		+ "Apply, Restore defaults..� ..........", 1, "EQ",1, 0);
		 
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J122.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}

package com.interra.baton.testcaseSuite.Unicode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.AbstractScheduledService.Scheduler;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_AF002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private XmlRpcClient AdminBaton;
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<To Verify that option   'Explore a folder' working fine if location is given in Unicode chars.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_AF002,UNICODE_POS_GUI_AF004");
		attributeMap
				.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_AF002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_AF002,AF004.",1);
		/** Register a Shared  location, Local Location, Ftplocation */
		map = new TreeMap<String, String>();
		map.put("Location *",
				SuiteUtility.accessSuiteUtility().getSharedLocationPath());
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			/** Register a Shared location */
			ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		//Schedule A file 
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/©«Æ«ã«Æ«å«Æ/ϪҪժتDEF/";
		Folders.accessFolders().scheduleTask(path + "CABACI3_Sony_A.jsv", "Global Test Plan", "null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// To validate file schedule properly. we open the VR of the file.
		//Validation
		
		int flag=0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		if(elem.getText().contains("CABACI3_Sony_A.jsv")){
			flag=1;
			break;	
			}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled through Shared Location when file is put in Folder with unicode name....... "
				, 1, "EQ",flag,1);
		
		}
	
	
	/*******************
	 * Clean the State 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 *******************/
	public final void cleanState() throws XmlRpcException, IOException {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_AF002 ,AF004..... ",
						1);
		
		//Delete All the tasks
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		
		
//		//Delete Content Location
        Vector vector=new Vector();
        vector.addElement(map.get("Location *"));
        try{
		AdminBaton.execute("Setup.ContentLocations.remove", vector);
        }
        catch(Exception e){
        	e.printStackTrace();
        }
        
        }

}

package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0677 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if the report gets opened in new tab when clicked on the "
				+ "completed File Name if the check for �Do Not Open Verification Report in New Tab>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0677");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0677(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0677.",1);
		 /**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams1 = new Vector();
		 verifyFileParams1.addElement("Global Test Plan");
		 verifyFileParams1.addElement("");
		 verifyFileParams1.addElement("High");
		 verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash"
				 + "/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		  /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		 Browser.getBrowserInstance().delay(5);
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				 ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			 if (elem.getText().trim().equals("Search")) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the search button.",1,"EQ",
						 WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				 break;
				 }
			 }
			for(WebElement e : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
				if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
					TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button. ",1,	"EQ",
							WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
					break;
				}
			}
		 Browser.getBrowserInstance().delay(5);
		 /**  Open VR. **/
		 String previous = objBrowser.getDriverInstance().getWindowHandle();
		 ElementParser parse = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		 WebElement wb  = parse.getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
			 if(elem.getText().trim().equals("DASH_vod.mpd")){
				 WebUtility.accessWebUtility().clickElement(elem);
					 Browser.getBrowserInstance().delay(2);
					 break;
        			}
        		}
		 // Switch to another window.
		 for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			 objBrowser.getDriverInstance().switchTo().window(winHandle);
			 }
		 Browser.getBrowserInstance().delay(5);
		 int result = 0;
		 for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") &&
						element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					TLM.accessTLM().addReport(" Report : New VR open successfully...", 1,"EQ",1,1);
					result = 1;
					break;
					}
				}
		 TLM.accessTLM().addReport("report gets opened in new tab when clicked on the completed.", 1,"EQ",result,1);
		 if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			{Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
			}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0677.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}

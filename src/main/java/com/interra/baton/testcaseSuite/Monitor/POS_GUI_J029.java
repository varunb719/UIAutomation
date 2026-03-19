package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.openqa.selenium.Keys;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Go to option on Tasks page will be available.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J029");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_J029 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J029.", 1);
		/** Schedule many files.  **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Disabled_Formats_Global Testplan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/10 minutes.mxf");	
		  /*******************************************************************/
		 for(int i = 0 ; i<100; i++){
			 try {
				 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				 } catch (Exception e2) {
					 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
					 return;
					 }
			 }
		 SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		/** Goto progress page.  **/
			Browser.getBrowserInstance().delay(30);
		 SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
	
		/** Change Row per page. **/
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("10")){
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Row per page 10 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(3);
		/** Enter Page number.  */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(elem.getAttribute("class") != null && 
					elem.getAttribute("class").equals("dgrid-page-input"))
			{	elem.clear();
				elem.sendKeys("3");
				try{
					elem.sendKeys(Keys.RETURN);
				}catch(Exception e){}
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/** Validation Point.   **/
		int PageStatus = 0;
		int Pagevalue = 0;
		ElementParser NextPageparser = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement nextwb = NextPageparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", nextwb)){
			try{
				SuiteUtility.accessSuiteUtility().dyn_values.put("%(start)s", "21");	
				SuiteUtility.accessSuiteUtility().dyn_values.put("%(end)s", "30");
				SuiteUtility.accessSuiteUtility().dyn_values.put("%(total)s", "100");
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("%(start)s - %(end)s of %(total)s Task"));
				System.out.println(elem.getText());
				
					if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("%(start)s - %(end)s of %(total)s Tasks"))){
					PageStatus = 1;
					}
				System.out.println(elem.getAttribute("value"));
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("3")){
					Pagevalue = 1;
					}
				}catch(Exception e){
					}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Page status is shown correct on Profile page.",1,"EQ",PageStatus, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Page value is shown correct on Profile page.",1,"EQ",Pagevalue, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J029.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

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

public class POS_GUI_J081 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton gives proper message in the Result column of All Task "
				+ "if some supported file is scheduled with unsupported Test Plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J081");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_J081 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J081.", 1);
		/** Testplan setting change.  **/
		TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Combo");
		list.add("Ignore");
		innerMap2.put("If format not supported by Baton",list);
		innerMap2.put("If format not supported by Test Plan",list);
		innerMap1.put("Errors", innerMap2);
		FormatTable.put("Common settings", innerMap1);
		Testplan.accessTestplan().verificationsettings(FormatTable);
		Browser.getBrowserInstance().delay(10);
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Validate the result **/
		int resutl1 = 0;
		int resutl2 = 0;
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			try{
				if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("unknown")){
					resutl1 = 1 ;
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					Browser.getBrowserInstance().delay(1);
					for (WebElement tip : ElementParser.accessParser().getListOfChildElements(
							ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())){
						if(tip.getAttribute("class").contains("dijitTooltip")){
							for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(tip)){
								System.out.println(ele.getText());
								System.out.println(SuiteUtility.accessSuiteUtility().getValue("Unknown"));
								if(tip.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Unknown")+" : "+SuiteUtility.accessSuiteUtility().getValue("\"File has 0 errors, 0 warnings\"")) 
										|| tip.getText().equals("Unknown : File has 0 errors, 0 warnings")){
									resutl2 = 1 ;
									break outer;
									}
							}
						}
					}
				}
			}catch(Exception e){}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton gives proper image in the Result column of "
				+ "All Task if some unsupported file is scheduled in Baton.",1,"EQ",resutl1, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton gives proper tooltip in the Result column of "
				+ "All Task if some unsupported file is scheduled in Baton.",1,"EQ",resutl2, 1);
		
	
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J081.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Combo");
		list.add("Error");
		innerMap2.put("If format not supported by Baton",list);
		innerMap2.put("If format not supported by Test Plan",list);
		innerMap1.put("Errors", innerMap2);
		FormatTable.put("Common settings", innerMap1);
		Testplan.accessTestplan().verificationsettings(FormatTable);
	}
}
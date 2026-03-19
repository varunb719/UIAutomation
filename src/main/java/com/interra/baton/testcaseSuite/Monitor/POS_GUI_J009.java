package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Tool tip is displayed on All Tasks page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J009");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J009.", 1);
		// To schedule a file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
			return;
		}

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		
		int resutl1 = 0;
		int resutl2 = 0;
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf" ;
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			try{
				if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")){
					resutl1 = 1 ;
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					Browser.getBrowserInstance().delay(1);
					for (WebElement tip : ElementParser.accessParser().getListOfChildElements(
							ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())){
						if(tip.getAttribute("class").contains("dijitTooltip")){
							for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(tip)){
								System.out.println(ele.getText());
								if(tip.getText().equals(path)){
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
		/** Check for Testplan.  **/
		int resutl11 = 0;
		int resutl22 = 0;
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			try{
				if(elem.getText().equals("Global Test Plan With all check enable")){
					resutl11 = 1 ;
					Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			        actions.moveToElement(elem).build().perform();
					Browser.getBrowserInstance().delay(1);
					for (WebElement tip : ElementParser.accessParser().getListOfChildElements(
							ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())){
						if(tip.getAttribute("class").contains("dijitTooltip")){
							for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(tip)){
								TLM.accessTLM().addReport("[REPORT | Testcase] : Data2  : "+ ele.getText(),1);
								if(ele.getText().equals("Global Test Plan With all check enable")){
									resutl22 = 1 ;
									break outer;
									}
							}
						}
					}
				}
			}catch(Exception e){}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton gives proper image in the Result column of "
				+ "All Task if some unsupported file is scheduled in Baton.",1,"EQ",resutl11, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton gives proper tooltip in the Result column of "
				+ "All Task if some unsupported file is scheduled in Baton.",1,"EQ",resutl22, 1);
		
		
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J009.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
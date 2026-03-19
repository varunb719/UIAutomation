package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W139 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton does not delete all the Recent Profile if user click on "
				+ "Delete All Recent Profile button and then click on Cancel button in the confirmation message.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W139");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W139 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W139.",1);
		/********** Profile a file. *************/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path + "/AVI/Memnon/AV-007190_XXXX.avi");
		for(int i=0;i<5;i++){
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		}
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/** Delete profile and cancel.**/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON","Backward");
		
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb2 = elementparser2.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", wb2)){
			if(elem.getText().equals("Delete")){
				TLM.accessTLM().addReport(" [ REPORT | deleteAllCheckers ] : Click on Delete Button successfully... ", 1, 
						"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on OK Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
		int flag = 0;
		Browser.getBrowserInstance().delay(5);
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				if(element.getText().equals("1 - 5 of 5 Tasks")){
                    flag = 1;
                    break;
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] : Baton does not delete all the Recent Profile if user click on "
				+ "Delete All Recent Profile button and then click on Cancel button in the confirmation message.", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W139.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}


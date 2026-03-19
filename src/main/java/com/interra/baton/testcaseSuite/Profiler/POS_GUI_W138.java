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

public class POS_GUI_W138 {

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
		attributeMap.put("SCENARIO","<Verify that Baton delete all the Recent Profile if user "
				+ "click on Delete All Recent Profile button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W138");
		attributeMap.put("SVN_REVISION","72962");
	}

	public POS_GUI_W138 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W138.",1);
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";
		/** Profile  files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		for(int i=0; i<5; i++){
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		}
		/**** Wait for 10 mins. ****/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		for(WebElement element: ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
				.processElementAsForm("TASK_PAGE_ACTION").getElementObj())){
			if(null!=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("adminactions")){
				element.click();
				break;
			}
		}
		
		for(WebElement e:ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())){
		      if(e.getText().equals("Delete All Profiles")){
		    	  Browser.getBrowserInstance().delay(2);	
		    	  e.click();
		    	  WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		    	  TLM.accessTLM().addReport(" [ MonitorTask | Task Action ] : Clicking done on the OK button",1,"EQ",
		    			  WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton") == 1 ? 1 : 0, 1);
		    	  }
		      }
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(3);
		int bit = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if(elem.getText().equals("There are no Tasks to display.")){
				bit = 1;
				break;
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Baton delete all the Recent Profile if user "
				+ "click on Delete All Recent Profile button",1,"EQ",bit, 1);
		
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W138.",1);
		/******************** Delete Profile files.. ***************************/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		}

}

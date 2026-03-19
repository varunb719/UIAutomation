package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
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

public class POS_GUI_W064 {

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
		attributeMap.put("SCENARIO","<Verify that rows per page shown on Profile->Recent Profiles "
				+ "page can be modified from this page only.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W064 ,POS_GUI_W066 ,POS_GUI_W068 ,POS_GUI_W069");
		attributeMap.put("SVN_REVISION","69845");
	}

	public POS_GUI_W064 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W064.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+"MXFStreams"+File.separator+"10 minutes.mxf";
		/** Profile 50 files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		for(int i=0 ; i<50;i++){
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
			}
		/**** Wait for 10 mins. ****/
		Profiler.accessProfiler().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		Profiler.accessProfiler().gotoProfiler();
		/** Change Row per page. **/
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("50")){
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Row per page 50 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***** Check number of files ******/
		int count = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
		for(WebElement elem : elemList){
			if(elem.getText().trim().contains("10 minutes.mxf")){
				count = count + 1;
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Rows Per Page shown on Profile page modified from this page.",1,"EQ",count, 50);
		Profiler.accessProfiler().gotoProfiler();
		/** check Go to option ( should not present ) **/
		int Preflag = 1; 
		ElementParser parser = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement wb2 = parser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb2)){
			if(elem.getAttribute("aria-label") != null && elem.getAttribute("aria-label").equals("Go to next page")
					&& elem.getAttribute("tabindex").equals("0")){
				Preflag = 0;
				break;  
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Go to next page not shown on Profile page.",1,"EQ",Preflag, 1);
		Profiler.accessProfiler().gotoProfiler();
		/** Change Row per page. **/
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(element.getText().equals("10")){
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Row per page 10 selected.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** check Go to option ( should present ) **/
		Profiler.accessProfiler().gotoProfiler();
		int Postflag = 0; 
		ElementParser parser2 = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement wb3 = parser2.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)){
			if(elem.getAttribute("aria-label") != null && elem.getAttribute("aria-label").equals("Go to next page")
					&& elem.getAttribute("tabindex").equals("0")){
				Postflag = 1;
				TLM.accessTLM().addReport(" [ Folders | Testcase ] : Clicked on next page button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;  
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Go to next page shown on Profile page.",1,"EQ",Postflag, 1);
		Browser.getBrowserInstance().delay(2);
		/** Page should be changed  **/
		int PageStatus = 0;
		int Pagevalue = 0;
		ElementParser NextPageparser = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement nextwb = NextPageparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", nextwb)){
			try{
				if(elem.getText().equals("11 - 20 of 50 Tasks")){
					PageStatus = 1;
					}
				System.out.println(elem.getAttribute("value"));
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("2")){
					Pagevalue = 1;
					}
				}catch(Exception e){
					}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Page status is shown correct on Profile page.",1,"EQ",PageStatus, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Page value is shown correct on Profile page.",1,"EQ",Pagevalue, 1);
		/** **/
		Profiler.accessProfiler().gotoProfiler();
		int lastpage = 0; 
		ElementParser parser3 = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement wb4 = parser3.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb4)){
			try{
				if(elem.getAttribute("aria-label") != null && elem.getAttribute("aria-label").equals("Go to last page")
						&& elem.getAttribute("tabindex").equals("0")){
					lastpage = 1;
					TLM.accessTLM().addReport(" [ Folders | Testcase ] : Clicked on Go to last page button.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
					}
				}catch(Exception e){
							}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Go to last page shown on Profile page.",1,"EQ",lastpage, 1);
		/** Page should be changed  **/
		int lastPageStatus = 0;
		int lastPagevalue = 0;
		ElementParser lastPageparser = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement lastwb = lastPageparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", lastwb)){
			try{
				if(elem.getText().equals("41 - 50 of 50 Tasks")){
					lastPageStatus = 1;
					}
				System.out.println(elem.getAttribute("value"));
				if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("5")){
					lastPagevalue = 1;
					}
			}catch(Exception e){
				
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Last page status is shown correct on Profile page.",1,"EQ",lastPageStatus, 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Last page value is shown correct on Profile page.",1,"EQ",lastPagevalue, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W064.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}

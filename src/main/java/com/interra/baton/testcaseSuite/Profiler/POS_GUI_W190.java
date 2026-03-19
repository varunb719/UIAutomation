package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W190 {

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
		attributeMap.put("SCENARIO","<Verify that user can compare 2 profiled files from recent profiles page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W190");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W190 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W190.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
//		/** Profile files. **/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Bell/TESTPOP1SD-30" ,new String []{"ALL"});
		String Path1 = Path + "/LXFStreams/Bell/TESTPOP1SD-30";
		Path1 = Path1.replace("/", "\\");
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().profileTask(Path + "/H264Bitstreams/BBC/Adaptive_test_interra.264",new String []{"ALL"});
		String Path2 = Path + "/H264Bitstreams/BBC/Adaptive_test_interra.264";
		Path2 = Path2.replace("/", "\\");
//		/** Wait for finishing the profile. **/
		Profiler.accessProfiler().waitForTaskFinished();
		/** Select all file. **/
		Profiler.accessProfiler().gotoProfiler();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON","Backward");
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/** Click on Compare button. **/
		
		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel(SuiteUtility.accessSuiteUtility().getValue("Compare"));
		
//		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
//		WebElement element = elementparser2.getElementObj();
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
//			if (ele.getAttribute("data-dojo-attach-point") != null
//					&& ele.getAttribute("data-dojo-attach-point").equals("comparebtnText")) {
//				this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Compare Button" + " .. ", 1,
//						"EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
//				break;
//			}
//		}
		
		
		elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb = elementparser.getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", wb)){
			System.out.println(e.getText().trim());
			if(e.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Compare Reports"))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on "+ e.getText() 
				+ " button for Compare Reports Files",1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** Switch to new tab. **/
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		/** Validate button. **/
		int button = 0;
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
// 		ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
		ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elemObjbutton.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Toggle side bars")) || elemObjbutton.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Switch tasks")) 
					|| elemObjbutton.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Compare selected tracks"))){
				button += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : lower panel button.",1, "EQ",button,3);
		int tab = 0;

		/*** Checking Tracks, Summary & Tracks Button ***/
		tab += SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(SuiteUtility.accessSuiteUtility().getValue("Summary"));
		tab += SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(SuiteUtility.accessSuiteUtility().getValue("Export"));
		tab +=  SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText(SuiteUtility.accessSuiteUtility().getValue("Tracks"));

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tabs of upper panel.",1, "EQ",tab,3);
		int flag = 0 ;
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("a",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			      if(elemObjbutton.getText().equals(Path1) || elemObjbutton.getText().equals(Path2) ){
				    flag += 1 ;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :In center pane on lower side following information is also present:Left File path, Right File path",1, "EQ",flag, 2);
		/** Switch back to original browser (first window). **/
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
//		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user cannot compare more then 2 profiled reports",1, "EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W190.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}

}

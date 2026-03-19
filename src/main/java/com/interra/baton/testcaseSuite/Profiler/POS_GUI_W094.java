package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W094 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Delete all Recent Profiles button should delete all the profiles from recent tasks tab");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W094");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W094 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W094.",1);
		
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		/** Profile 50 files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		for (int i = 0; i < 5; i++) {
			try {
				AdminBaton.execute("Profiles.profileFile", parameters);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		String path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Diff/MPEG1_Layer2_1";
		/** Profile 50 files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(path1);
		for (int i = 0; i < 5; i++) {
			try {
				AdminBaton.execute("Profiles.profileFile", parameters1);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		/**** Wait for sometimes ****/
		Profiler.accessProfiler().waitForTaskFinished();
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("adminactions")) {
				element.click();
				System.out.println("click1");
				break;
			}
		}

		for (WebElement e : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())) {
			if (e.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Delete All Profiles"))) {
				Browser.getBrowserInstance().delay(2);
				e.click();
				System.out.println("click2");
				break;
			}
		}

//		no translation of delete all profiles in portuguese
		int flag = 0;
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(0)s", "delete all profiles");
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div", popup)) {
			System.out.println(elm.getText());
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("Are you sure you want to")+" "+SuiteUtility.accessSuiteUtility().getValue("delete all profiles"));
			System.out.println(elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Are you sure you want to")+" "+SuiteUtility.accessSuiteUtility().getValue("delete all profiles")));
			// if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Are you sure you want to %(0)s"))){
			 if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Are you sure you want to")+" "+SuiteUtility.accessSuiteUtility().getValue("delete all profiles"))){
					
			
			
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp(SuiteUtility.accessSuiteUtility().getValue("OK"));
//				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton");
				flag = 1;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All profiles successfully deleted from the Admin Action .... ", 1, 
				"EQ", flag , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W094.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
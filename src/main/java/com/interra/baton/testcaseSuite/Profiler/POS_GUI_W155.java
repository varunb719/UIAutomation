package com.interra.baton.testcaseSuite.Profiler;

import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W155 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that result flag is hyperlinked and clicking on that,profiler report opens up for profiled task when stream has  errors(red flag).");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W155, POS_GUI_W160");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_W155(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W155.", 1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/interrad.lic";

		/** Profile files. **/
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

		Profiler.accessProfiler().waitForTaskFinished();

		/** To get the green flag. **/
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", form)) {
			if(elm.getTagName().equals("td") &&  elm.getAttribute("class").contains("field-File-Format")){
				flag = 1 ;
			}
			if(flag == 1 && elm.getTagName().equals("img") && elm.getAttribute("src").contains("result_failure")){
				elm.click();
				flag = 2;
			}
			if(flag == 2){
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unknown found for file format and  Result flag hyperlink successfully found to be red for error file and successfully got clicked ..... ",
				1, "EQ", (flag == 2) ? 1 : 0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W155.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
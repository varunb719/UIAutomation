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

public class POS_GUI_W154 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that result flag is  hyperlinked and clicking on that,profiler report opens up for profiled task when stream has no errors(green flag).");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W154");
		attributeMap.put("SVN_REVISION","72962");
	}

	public POS_GUI_W154 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W154.",1);
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/hantro/Hantro1.mp4";
		/** Profile  files. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
			}catch(Exception e){
				e.printStackTrace();
				}
		Profiler.accessProfiler().waitForTaskFinished();
		/** To get the green flag. **/
		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", form)){
			if(null != elm.getAttribute("src") && elm.getAttribute("src").contains("result_success.svg")){
				elm.click();
				flag = 1;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Result flag hyperlink successfully found to be green and successfully got clicked ..... ",1,"EQ",flag, 1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W154.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}

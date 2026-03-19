package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.HashMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1051 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check the value of speech content under program loudness in testplan created from profiles report in fresh setup");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1051");
		attributeMap.put("SVN_REVISION", "89633");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1051(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***  Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1051 ]",1);
		/************* Profile a file. *******************/
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> parameters = new Vector<String>();
		parameters.addElement(Path + File.separator +"Baton Regression" + File.separator +"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"MP4Streams"+File.separator+"bodyguard.mp4");
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("File to profile is not Found. Reason " + e.toString(), 1,"EQ",0,1);
			return ;
		}
		Profiler.accessProfiler().waitForTaskFinished();
		/********* Create Test Plan By Profiling a file   **********/
		HashMap<String,String> TestData = new HashMap <String, String>();
		TestData.put("Source", "Profile");
		TestData.put("Profile", "bodyguard.mp4");
		TestData.put("Name", "TP_A_1051");
		TestData.put("Confirmation", "Yes, take me to Test Plan Editor");   
		Testplan.accessTestplan().createTestPlan(TestData);
		/******** Verifying Speech Content Value (Should be 20% )   ******/
		Testplan.accessTestplan().openTestplan("TP_A_1051");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		/***  expand drop down  ***/
		TestplanNew.accessTestplanNew().clickToOpenSubSettings("Program Loudness");
		ElementParser parser =  ElementParser.accessParser().processElementAsForm("SPEECH_CONTENT");
		WebElement element   =   parser.getElementObj();
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", element)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("20")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[ Validation Point ] : Speech Content is 20 ", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1051", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1051");
		String []s = {"bodyguard.mp4"};
		Profiler.accessProfiler().deleteProfileTask(s, 1);
	}
}

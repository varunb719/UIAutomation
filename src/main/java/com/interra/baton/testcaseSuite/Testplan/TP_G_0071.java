package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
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

public class TP_G_0071 {

	public HashMap<String, String> attributeMap = null;
	private XmlRpcClient AdminBaton;

	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that from profile new check 'Source Scan Type' in VC3/DNxHD has been added.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0071,TP_G_0079");
		attributeMap.put("SVN_REVISION", "89257");
	}
	public TP_G_0071(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /*** Start Here ***/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Report | executeTSestcase ] : Execution initiated for TP_G_0071", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector<String> parameters = new Vector<String>();
		parameters.addElement(Path+File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"Televisa Media"+File.separator+"BTN-30159"+File.separator+"MIMARIDOTIENEFAMILIA_DISTRIBUCIONSINCORTES_10.mxf");
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("File is not found to profile "+e.toString(), 1);
			return;
		}
		Profiler.accessProfiler().waitForTaskFinished();
		/********* Create Test Plan By Profiling a file   **********/
		HashMap<String,String> TestData = new HashMap <String, String>();
		TestData.put("Source", "Profile");
		TestData.put("Profile", "MIMARIDOTIENEFAMILIA_DISTRIBUCIONSINCORTES_10.mxf");
		TestData.put("Name", "TP_G_0071");
		TestData.put("Confirmation", "Yes, take me to Test Plan Editor");   
		Testplan.accessTestplan().createTestPlan(TestData);
		/******** Verifying Log & Check Corresponding to (Source Scan Type) attribute   ******/
		TreeMap<String,TreeMap<String,String>> map = Testplan.accessTestplan().getLCDetailsForSpecificSection("TP_G_0071","DNxHD Video");
		/***  Verifying Log And Check of Source Scan Attributes  ***/
		int result = 0;
		for(String outterKey : map.keySet()){
			if(outterKey.contains("Source Scan Type")){
				if(map.get(outterKey).get("Check").equals("false") && map.get(outterKey).get("Log").equals("false")){
					result = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[ Report | Source Scan Type Check and Log are Disable ]",1, "EQ", result, 1);
		/***   Merged With TP_G_0079  ***/
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().clickOnTestPlanCheckUsingName("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("PSE Guidelines");
		ElementParser parser = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement pane = parser.getElementObj();
		for(WebElement el : ElementParser.accessParser().getListOfElements("td", pane)){
			if(el.getText().equals("NAB-J (v 1.0)")) {
				TLM.accessTLM().addReport("[Validation Point] NAB-J is present in PSE guidelines:", 1, "EQ",1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport("[Validation Point] NAB-J is present in PSE guidelines:", 1, "EQ", 0, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0071", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0071");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

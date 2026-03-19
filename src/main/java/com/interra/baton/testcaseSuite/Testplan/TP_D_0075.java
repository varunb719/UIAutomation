
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0075 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that tag option is  working properly when testplan is created from profile.>"
				+ "Check that option of multiple severity is displayed if we create test plan from profile report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0075,TP_A_0419");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_D_0075(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0075", 1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ File.separator + "BatonDump"+ File.separator + "TestStreams" + File.separator + "MXF" +
		 File.separator +"10 minutes.mxf";

		// Profile a file
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		ArrayList<String> list = new ArrayList<String>();
		list.add("10 minutes.mxf");
		Profiler.accessProfiler().waitForTaskFinished();
		// Generate testplan
		Profiler.accessProfiler().generateProfiledTestPlan(list, "TP_D_0075");
		Browser.getBrowserInstance().delay(4);
		// Click on Apply tags option
		Testplan.accessTestplan().openTestplan("TP_D_0075");
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Black Frames");
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		try
		{
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("div", tablist))
		{
			if( eleminner.getAttribute("title") != null && eleminner.getAttribute("title").contains("Add") && eleminner.getAttribute("title") != null && 
					eleminner.getAttribute("title").equals("Add"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks option",1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1:0,1);
				break;
		}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		// Validate multiple severity can be defined
		flag=0;
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Black Frames");
		 tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		 for(WebElement eleminner: ElementParser.accessParser().getListOfElements("div", tablist))
		 {
		 	if(eleminner.getAttribute("class").equals("multipleSeverityBox") && eleminner.getAttribute("class") != null)
			{
		 		flag++;
			}
		 		if(flag==2)
					break;
			 }
		 TLM.accessTLM().addReport("Report|Testcase]: Multiple severity defined in the testplan", 1,"EQ",flag,2);
		}
		catch(Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:"+ e.toString(),1);
		}
		/******************************************TP_A_419 ends*****************************************************/
	     // Validate the  tags icon
		Testplan.accessTestplan().openTestplan("TP_D_0075");
		Browser.getBrowserInstance().delay(4);
		WebElement wbj = ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", wbj)) {
			if (ele.getAttribute("class") != null && ele.getAttribute("class").equals("ApplyTags")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Select tags to apply
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format", "Add");
		taglist.put("Frame Rate", "Add");
		Testplan.accessTestplan().editTags(taglist);

		// Validate tags are applied successfully
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			System.out.println(confirm);
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		String tag=Testplan.accessTestplan().hoveroverTag("TP_D_0075");
		System.out.println("Tag available == "+  tag);
		TLM.accessTLM().addReport("Report|Testcase]: Tags applied", 1, "EQ", (tag.contains("4K") ==true && tag.contains("50.00") ==true &&
				tag.contains("29.97") ==true &&
				tag.contains("23.976") ==true && tag.contains("59.94") ==true && tag.contains("25.00") ==true ) ? 1:0 ,1);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0075", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0075");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

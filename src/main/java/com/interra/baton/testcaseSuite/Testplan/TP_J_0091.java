package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0091 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that If Analyze Sidecar Captions/Subtitles check is enabled in "
				+ "Global settings then it should reflect in every testplan and inside the testplan settings>Data Settings "
				+ "Analyze Sidecar Captions/Subtitles check should be enabled and in inherit state");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0091");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_J_0091(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0091.. ", 1);
//		Testplan.accessTestplan().gotoTestplanPage();
		Navigator.navigateTo("Verification Settings");
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				WebUtility.accessWebUtility().clickElement(Name);
			}
			if (Name.getText().equals("Data settings")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		int flag=0;
		wb=ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) 
			{
				TLM.accessTLM().addReport("Analyze sidecar captions feature found successfully", 1);
				flag++;

				for(WebElement e2: ElementParser.accessParser().getListOfElements("input", ele))
				{
					// Enable the check
					if(e2.getAttribute("role") != null && e2.getAttribute("role").equals("checkbox") && e2.getAttribute("aria-disabled") !=null &&e2.getAttribute("aria-disabled").equals("false"))
					{
						TLM.accessTLM().addReport("Report| Testcase]: Clicked on Analyze Sidecar captions feature", 1, "EQ", WebUtility.accessWebUtility().clickElement(e2) ==1 ? 1 : 0, 1);
						flag++;						
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [Report|Testcase]:Check enabled", 1, "EQ", flag, 2);
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		for(WebElement ele: ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(ele.getAttribute("data-dojo-attach-point") !=null && ele.getAttribute("data-dojo-attach-point").equals("containerNode") && ele.getText().trim().equals("Save")) 
			{
				TLM.accessTLM().addReport("Report| Testcase]: Changes saved", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele) ==1 ? 1 : 0, 1);
				break;
			}
		}
		/* Validate changes in global setting are reflected in testplan  */
		flag=0;
		Testplan.accessTestplan().openTestplan("QuickTime MP4 Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Data settings");
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		outer:	for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) 
			{


				for(  WebElement e3: ElementParser.accessParser().getListOfElements("ALL", ele))
				{

                     //Validate check is enabled
					if(flag==1 && e3.getTagName().equals("input") &&  e3.getAttribute("role") != null && e3.getAttribute("role").equals("checkbox") 
							&& e3.getAttribute("aria-disabled") !=null &&e3.getAttribute("aria-disabled").equals("true") && e3.getAttribute("checked") != null 
							&& e3.getAttribute("checked").equals("true"))
					{
						TLM.accessTLM().addReport("Report| Testcase:]Check is in enabled mode", 1);


						flag++;
					}
					else if(e3.getTagName().equals("span") && e3.getText().trim().equals("Inherit"))
					{
						TLM.accessTLM().addReport("Report| Testcase:]Check is in inherit state", 1);
						flag++;
					}
					if(flag==2)
						break outer;
				}

			}
		}
      // Change setting back to disabled
//		Testplan.accessTestplan().gotoTestplanPage();
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		SettingName = ElementParser.accessParser().getListOfElements("span", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("Common settings")) {
				WebUtility.accessWebUtility().clickElement(Name);

			}
			if (Name.getText().equals("Data settings")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}
		wb=ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) 
			{

				for(WebElement e2: ElementParser.accessParser().getListOfElements("input", ele))
				{
					if(e2.getAttribute("role") != null && e2.getAttribute("role").equals("checkbox") && e2.getAttribute("aria-disabled") !=null &&e2.getAttribute("aria-disabled").equals("false"))
					{
						TLM.accessTLM().addReport("Report| Testcase]: Clicked on Analyze Sidecar captions feature", 1, "EQ", WebUtility.accessWebUtility().clickElement(e2) ==1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}


	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0091 ..... ", 1);
	}
}


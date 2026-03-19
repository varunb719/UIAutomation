package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0100 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verification of timeunits as per 101 in various sections mentioned in 100");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0100, TP_J_0101");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_J_0100(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0100.. ", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Container settings");
		Browser.getBrowserInstance().delay(2);
	
		int flag=0;
		WebElement wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("Content Layout")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getText() != null && e2.getText().equals("Content Layout"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		//expand dropdown
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("tolerance")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getAttribute("role") !=null && e2.getAttribute("role").equals("option"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		
		for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("tolerance_frames")) 
			{
				if(ele.getText().contains("frames"))
					TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of frames in label for CONTENT LAYOUT " , 1, "EQ", 1, 1);
				else
					TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of frames couldnt be verified in node.  Text: " + ele.getText(), 1, "EQ", 0, 1);
			}
		}
		
		flag =0;
		String content = "";
		wb= ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		if(wb.getText() != null)
		{
			content = wb.getText();
			
			if(content.contains("msec") && content.contains("sec") && content.contains("min") && content.contains("hr") && content.contains("hh:mm:ss:msec"))
				flag =1;
			else
				TLM.accessTLM().addReport("Content of popup :" + content, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of supported units in dropdown for CONTENT LAYOUT " , 1, "EQ", flag, 1);

		
		
		
		// verification of audio settings options
		
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Audio settings");
		Browser.getBrowserInstance().delay(2);
	
		flag=0;
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("TestTone")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getText() != null && e2.getText().equals("Test Tone"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		//expand dropdown
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("name")!= null && ele.getAttribute("name").equals("Test Tone") && ele.getAttribute("nameofnode").equals("MinimumDuration")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getAttribute("role") !=null && e2.getAttribute("role").equals("option"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		flag =0;
		content = "";
		wb= ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		if(wb.getText() != null)
		{
			content = wb.getText();
			
			if(content.contains("msec") && content.contains("sec") && content.contains("min") && content.contains("hr") && content.contains("hh:mm:ss:msec") && content.contains("frame(s)"))
				flag =1;
			else
				TLM.accessTLM().addReport("Content of popup :" + content, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of supported units in dropdown for TEST TONE " , 1, "EQ", flag, 1);

		
		//for phase mismatch
		
		flag=0;
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("PhaseMismatch")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getText() != null && e2.getText().equals("Phase Mismatch"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		//expand dropdown
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("name")!= null && ele.getAttribute("name").equals("Phase Mismatch") && ele.getAttribute("nameofnode").equals("MinimumDuration"))
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getAttribute("role") !=null && e2.getAttribute("role").equals("option"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		flag =0;
		content = "";
		wb= ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		if(wb.getText() != null)
		{
			content = wb.getText();
			
			if(content.contains("msec") && content.contains("sec") && content.contains("min") && content.contains("hr") && content.contains("hh:mm:ss:msec") && content.contains("frame(s)"))
				flag =1;
			else
				TLM.accessTLM().addReport("Content of popup :" + content, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of supported units in dropdown for PHASE MISMATCH" , 1, "EQ", flag, 1);


		
		//for SHORT FORM CONTENT DURATION
		
		flag=0;
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("nameofnode").equals("AudioProgramLoudness")) 
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getText() != null && e2.getText().equals("Program Loudness"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		//expand dropdown
		wb=ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer:  for(WebElement ele: ElementParser.accessParser().getListOfElements("tr", wb))
		{
			if(ele.getAttribute("nameofnode") !=null && ele.getAttribute("name")!= null && ele.getAttribute("name").equals("Program Loudness") && ele.getAttribute("nameofnode").equals("PLSFCD"))
			{
				for(WebElement e2: ElementParser.accessParser().getListOfElements("span", ele))
				{	// Enable the check
					if(e2.getAttribute("role") !=null && e2.getAttribute("role").equals("option"))
					{
						WebUtility.accessWebUtility().clickElement(e2);
						break outer;
					}
				}
			}
		}
		flag =0;
		content = "";
		wb= ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		if(wb.getText() != null)
		{
			content = wb.getText();
			
			if(content.contains("msec") && content.contains("sec") && content.contains("min") && content.contains("hr") && content.contains("hh:mm:ss:msec") && content.contains("frame(s)"))
				flag =1;
			else
				TLM.accessTLM().addReport("Content of popup :" + content, 1);
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase] : Verification of supported units in dropdown for SHORT FORM CONTENT DURATION " , 1, "EQ", flag, 1);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0100 ..... ", 1);
	}
}


package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0466 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that complex restriction supported for the Display Aspect Ratio, Pixel Aspect Ratio and Resolution.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0466");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0466(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0466. ", 1);

		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		String golden = "{Display Aspect Ratio={Log=ON, Check=ON}, Pixel Aspect Ratio={Log=OFF, Check=OFF}, Resolution={Log=ON, Check=OFF}}";
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		HashMap<String, HashMap<String, String>> mlogschecks = new HashMap<String, HashMap<String, String>>();
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Display Aspect Ratio");
		FeatureList.add("Pixel Aspect Ratio");
		FeatureList.add("Resolution");

		// Validate the log and checks for all features
		mlogschecks=Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		if(mlogschecks.toString().equals(golden))
		{
			TLM.accessTLM().addReport("Report|Testcase]: All logs,checks validated", 1, "EQ", 1,1);
		}
		else
		{
			TLM.accessTLM().addReport("Report|Testcase]: All logs,checks validated"+mlogschecks, 1,"EQ",0,1);
			return;
		}

		// Enable checks for the 2 features
		value.add("Check");
		map.put("Resolution", value);
		map.put("Pixel Aspect Ratio" , value);
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);

		// Add complex restrictions 
		for(String feature: FeatureList)
		{
			Testplan.accessTestplan().ClickOnTestPlanCheck(feature);
			func(feature);
		}

	}
	void func(String feature)
	{
		WebElement elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement ele: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(ele.getAttribute("class") != null && ele.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")
					&& ele.getAttribute("data-dojo-attach-point") != null && ele.getAttribute("data-dojo-attach-point").equals("iconNode"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ", 
						WebUtility.accessWebUtility().clickElement(ele) ==1 ? 1:0,1);
				break;
			}
		}
		int count=0;
		// Validate complex restrictions are supported
		elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("table", elem))
		{
			if(eleminner.getAttribute("dojoattachpoint") != null && eleminner.getAttribute("dojoattachpoint").equals("RulesTable"))
			{
				for(WebElement ele: ElementParser.accessParser().getListOfElements("tr",eleminner))
				{
					if(ele.isDisplayed())
					{
						count++;
					}
				}

				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Complex restrictions are supported for "+feature,1,"EQ",count,2);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0466.... ", 1);
	}


}

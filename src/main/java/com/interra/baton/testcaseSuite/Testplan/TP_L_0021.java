package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_L_0021 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"check that only jpeg and jpg extension can be allowed to upload in image presence check");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_L_0021");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_L_0021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_L_0021", 1);

		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_L_0021");
		
		String filepath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			filepath = "batonDump\\Bitmap\\Detail.GIF";

		} else {
			filepath = "batonDump/Bitmap/Detail.GIF";
		}

		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_L_0021");
		Testplan.accessTestplan().openTestplan("TP_L_0021");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Image Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", ele)) {
			if (eleinner.getAttribute("data-dojo-attach-point") != null
					&& eleinner.getAttribute("data-dojo-attach-point").equals("imageUploader")) {
				TLM.accessTLM().addReport("[Report| Testcase]: Clicked on upload image", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);

				break;
			}
		}

		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + filepath;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").equals("image")) {
				if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
					Path = Path.replace("/", "\\");
				}
				Elem.sendKeys(Path);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}

		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Only JPEG images are supported.");
		TLM.accessTLM().addReport(
				"[ EXPECTED RESULT | TP_L_0021 ] : Error is displayed if any extension other than jpeg and jpg is uploaded.",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0021", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_L_0021");
	}
}

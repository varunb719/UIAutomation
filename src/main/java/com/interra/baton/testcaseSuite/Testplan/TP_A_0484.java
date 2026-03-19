package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.appSpecificLib.WebUtility;

public class TP_A_0484 {
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to save the testplan with image presence check enabled and severity as info.");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0484");
		attributeMap.put("SVN_REVISION", "79867");
	}
	public TP_A_0484(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0484", 1);
          //Upload an image
		Testplan.accessTestplan().deleteTestColorBarImage("Disney.jpg");
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		String filepath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Disney.jpg";

		}
		else{
			filepath = "batonDump/Bitmap/Disney.jpg";
		}
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Disney"); 
		FileDetails.put("Test Images", innermap);
		Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
		String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(message.equals("Test image uploaded successfully.")){
			this.objBrowser.objTLM.addReport(" [ Report | TestCase ] : Test Image file uploaded successfully ",1,"EQ",1,1);

		}
		else{

			this.objBrowser.objTLM.addReport(" [ Report | TestCase ] : Test Image file uploaded successfully ",1,"EQ",0,1);
		}
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0484");
		Testplan.accessTestplan().openTestplan("TP_A_0484");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String,ArrayList<String>> feature=new HashMap<String,ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		feature.put("Image Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(feature);
       // Check severity info for image presence check and select it
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		loop: for(WebElement element: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(element.getAttribute("role") != null && element.getAttribute("role").equals("option") && element.isDisplayed())
			{try
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown for severity",1,"EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1:0,1);
			}
			catch(Exception e)
			{
				element.click();
			}
			WebElement  tablist = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
			for (WebElement eleinner : ElementParser.accessParser().getListOfElements("td", tablist)) {
				if (eleinner.getText().trim().equals("Info"))
				{
					TLM.accessTLM().addReport("Report|Testcase]: Changed value to :" + eleinner.getText(), 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
					break loop;
				}

			}
			}
		}
		elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		// Select the image
		for(WebElement element: ElementParser.accessParser().getListOfElements("select", elem))
		{
			if(element.getAttribute("class") != null && element.getAttribute("class").equals("dijitMultiSelect") && 
					element.getAttribute("name") != null &&	element.getAttribute("name").equals("ImagePresent"))
			{
				if(ElementParser.accessParser().getFirstChildElement(element).getAttribute("value").equals("Disney.jpg"))
				{
					TLM.accessTLM().addReport("Report|Testcase]: Selected image", 1, "EQ", 
							WebUtility.accessWebUtility().clickElement(ElementParser.accessParser().getFirstChildElement(element))==1 ? 1:0,1);
					break;
				}
			}
		}
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "All", "CheckBox", "OFF", "Backward");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		WebUtility.accessWebUtility().refreshBrowser();

		// Validate value saved
		Browser.getBrowserInstance().delay(4);
		String severity=null;
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Image Presence");
		elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement element: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(element.getAttribute("role") != null && element.getAttribute("role").equals("option") && element.isDisplayed())
			{
				severity=element.getText().trim();
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Severity level saved as info",1,"EQ",severity.equals("Info") ? 1:0,1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0484", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0484");
		Testplan.accessTestplan().deleteTestColorBarImage("Disney");
	}
}

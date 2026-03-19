package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0856 {
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that User will be able to Upload Multiple images using the Browse and Upload buttons in the Upload Test Image page..");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0856");
		attributeMap.put("SVN_REVISION", "79867");
	}
	public TP_A_0856(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_0856", 1);
		//Upload an image
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		String filepath = null;
		String path1=null;
	
		if(Testplan.accessTestplan().isTestColorBarImageExists("Tom_AllQualityErr64") != 1 ){
			Testplan.accessTestplan().deleteImages("Tom_AllQualityErr64","Test Images");
		}
		if(Testplan.accessTestplan().isTestColorBarImageExists("Disney") != 1 ){
			Testplan.accessTestplan().deleteImages("Disney","Test Images");
		}
		
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Disney.jpg";
			path1="batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";

		}
		else{
			filepath = "batonDump/Bitmap/Disney.jpg";
			path1="batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		}

		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Disney"); 
		innermap.put(path1, "Tom_AllQualityErr64");
		FileDetails.put("TestImage", innermap);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0856");
		Testplan.accessTestplan().openTestplan("TP_A_0856");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String,ArrayList<String>> feature=new HashMap<String,ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		feature.put("Image Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(feature);
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();

		for(WebElement ele: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(ele.getText().trim().equals("Upload Image"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on upload image link", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1:0,1);
				break;

			}
		}
		WebElement webelementpop =	SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);	
		for(String type :FileDetails.keySet()){
			for(String fil : FileDetails.get(type).keySet()){
				String Path =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+fil;
				for (WebElement Elem :List1){		
					if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").equals("image")){
						if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
							Path = Path.replace("/", "\\");
						}
						Elem.sendKeys(Path);
						Browser.getBrowserInstance().delay(1);
						break;
					}
				}
				for(WebElement ele: ElementParser.accessParser().getListOfElements("span",webelementpop))
				{
					if(ele.getText().trim().equals("Upload"))
					{
						ele.click();
						break;
					}
				}}}

		SuiteUtility.accessSuiteUtility().closeBatonPopup();


		// Validate the images are present
		int size=0;
		elem=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement eleinner: ElementParser.accessParser().getListOfElements("select",elem))
		{
			if(eleinner.getAttribute("name") != null && eleinner.getAttribute("name").equals("ImagePresent") && eleinner.isDisplayed())
			{
				List<WebElement> element=ElementParser.accessParser().getListOfChildElements(eleinner);
				size=element.size();
				break;
			}

		}
		TLM.accessTLM().addReport("Report|Testcase]: Images uploaded are visible in image dropdown",1,"EQ",
				size ==1 ? 1:0,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0856", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0856");
	}
}

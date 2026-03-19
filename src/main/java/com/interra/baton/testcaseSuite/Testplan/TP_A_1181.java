package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1181 {
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that User will be able to Upload Multiple images using the Browse and Upload buttons in the Upload Test Image page..");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1181");
		attributeMap.put("SVN_REVISION", "79867");
	}
	public TP_A_1181(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_1181", 1);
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
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1181");
		Testplan.accessTestplan().openTestplan("TP_A_1181");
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
		Browser.getBrowserInstance().setAPIStepMark(1);
		

		// Validate the images are present
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	String text = null;
	for(WebElement elm : ElementParser.accessParser().getListOfElements("div", SuiteUtility.accessSuiteUtility().getBatonPopup("Status Message"))){
		if(elm.getAttribute("class").contains("dijitDialogPaneContent")){
			text = elm.getText();
		}
	}
	SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Status Message");
	TLM.accessTLM().addReport(
			"[Report TP_A_1181 ]: Invalid criteria specified for Image Presence. Error: Restriction of ImagePresent cannot be empty.]",
			1, "EQ",
			(text.contains("Invalid criteria specified for Image Presence. Error: Restriction of ImagePresent cannot be empty") && text.contains("Test Plan could not be saved")) ? 1 : 0,
			1);
	
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1181", 1);
		try{
			this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1181.", 1);
		
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1181", null);
		}catch (Exception e) {
			objBrowser.objTLM.addReport("[CLEANUP ERROR] : Failed to delete test plan - " + e.getMessage(), 0);
		}
	}
}

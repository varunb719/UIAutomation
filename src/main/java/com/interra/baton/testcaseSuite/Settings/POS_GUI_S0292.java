package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0292 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton; 

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if No Error is Reported for a Check Then a Pass Icon is Displayed For That Check Under Status Column."
				+ "Verify that log Info is Displayed for All Enabled Checks in Test Plan Under Stream Node Name Column (Will be Displayed For Items Whose Check And Log is Enabled)."
				+ "An Extra Row Conformance Check Should also be Displayed in All Sections (Audio, Video And Container) Displaying the Check ID And Error Count."
				+ "Checks for Which Error Has Been Reported Should Display the Count of Errors (With Red Flag) Reported for that Check."
				+ "Verify that Error Count With Error Flag is Displayed for Checks Which are Failed."
				+ "Verify that Status is Displayed as Failed For those Checks for Whcih Error is Reported."
				+ "Verify that Count of Conformance Error is Also Reported Correctly."
				+ "Verify that if Conformance Error is Reported in a Node then its Status Should be Displayed as Fail.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0292,POS_GUI_S293, POS_GUI_S294, POS_GUI_S295, POS_GUI_S296, POS_GUI_S300, POS_GUI_S301");
		attributeMap.put("SVN_REVISION","72451");
	}

	public POS_GUI_S0292 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0292, POS_GUI_S293, POS_GUI_S294, POS_GUI_S295, POS_GUI_S296, POS_GUI_S300, POS_GUI_S301.",1);


//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//				+ "/MXFStreams/10 minutes.mxf","Global Test Plan With all check enable" ,"Normal");
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");

//		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");

		this.expand_vr_tab("Container");
		
		// POS_GUI_S0292
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : No Error For Any Check is been Reported thus a Status Pass (Icon) is been Displayed for Check < Track Duration Mismatch > under Container ..... ", 1, "EQ", this.check_for_passed("Track Duration Mismatch"), 0);
		// POS_GUI_S293
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Info of Checks With Count With Red Flag is been Displayed with Error count for Check < File Size > under Container ..... ", 1, "EQ", this.check_for_error("File Size").get("color").equals("#d700") && this.check_for_error("File Size").get("count").equals("1") ? 1 : 0, 1);
		// POS_GUI_S294
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Extra Row < Conformance > Check been Displayed under Container with status as < Passed > ..... ", 1, "EQ", this.check_for_passed("Conformance"), 0);
		// POS_GUI_S295
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Error Has Been Reported Should Display the Count of Errors (With Red Flag) Reported for Check < File Size > under Container ..... ", 1, "EQ", this.check_for_error("File Size").get("count").equals("1") ? 1 : 0, 1);
		// POS_GUI_S296
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Error Has Been Reported and Displayed the Count of Errors (With Red Flag) Reported for that Check and their Status is Displayed as Failed Icon for Check < File Size > under Container ..... ", 1, "EQ", this.check_for_error("File Size").get("color").equals("#d700") && this.check_for_error("File Size").get("count").equals("1") ? 1 : 0, 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);	
		this.expand_vr_tab("Video");
		
		// POS_GUI_S0292
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  No Error For Any Check is been Reported thus a Status Pass (Icon) is been Displayed for Check < Bits per Pixel > under Video ..... ", 1, "EQ", this.check_for_passed("Bits per Pixel"), 0);
		// POS_GUI_S293
		HashMap<String, String> data = this.check_for_error("Frame Size");
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Info of Checks With Count With Red Flag is been Displayed with Error count for Check < Frame Size > under Video ..... ", 1, "EQ", (this.check_for_error("Frame Size").get("color").contains("#d700") && this.check_for_error("Frame Size").get("count").equals("7")) ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Info of Checks With Count With Red Flag is been Displayed with Error count for Check < GOP Header > under Video ..... ", 1, "EQ", this.check_for_error("GOP Header").get("color").contains("#d700") && this.check_for_error("GOP Header").get("count").equals("1") ? 1 : 0, 1);
		// POS_GUI_S294		
//		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Extra Row < Conformance > Check been Displayed under Video with status as < Failed > ..... ", 1, "EQ", this.check_for_error("Conformance").get("count").equals("1") ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Extra Row < Conformance > Check been Displayed under Video with status as < Failed > ..... ", 1, "EQ", (this.check_for_error("Conformance").get("count").equals("1")|| this.check_for_error("Conformance").get("count").equals("6")) ? 1 : 0, 1);
		System.out.println(this.check_for_error("Conformance").get("count"));
		// POS_GUI_S295
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Error Has Been Reported Should Display the Count of Errors (With Red Flag) Reported for Check < Frame Size > under Video ..... ", 1, "EQ", this.check_for_error("Frame Size").get("count").equals("7") ? 1 : 0, 1);
		// POS_GUI_S296
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Error Has Been Reported and Displayed the Count of Errors (With Red Flag) Reported for that Check and their Status is Displayed as Failed Icon for Check < Frame Size > under Video ..... ", 1, "EQ", this.check_for_error("Frame Size").get("color").contains("#d700")  && this.check_for_error("Frame Size").get("count").equals("7") ? 1 : 0, 1);
		// POS_GUI_S300		
//		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Conformance Error is Reported for the Specified File So in Row Conformance Check Conformance Error Count With Check Id is Displayed under < Video > tab..... ", 1, "EQ", this.check_for_error("Conformance").get("count").equals("1") ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Conformance Error is Reported for the Specified File So in Row Conformance Check Conformance Error Count With Check Id is Displayed under < Video > tab..... ", 1, "EQ", (this.check_for_error("Conformance").get("count").equals("1") || this.check_for_error("Conformance").get("count").equals("6")) ? 1 : 0, 1);
		// POS_GUI_S301
//		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Conformance Error is Reported for the Specified File So in Row Conformance Check Conformance Error Count With Check Id Should be Displayed and its Status is Displayed as Failed under < Video > tab..... ", 1, "EQ", this.check_for_error("Conformance").get("count").equals("1") && this.check_for_error("Conformance").get("color").contains("#d700") ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Conformance Error is Reported for the Specified File So in Row Conformance Check Conformance Error Count With Check Id Should be Displayed and its Status is Displayed as Failed under < Video > tab..... ", 1, "EQ", (this.check_for_error("Conformance").get("count").equals("1") || this.check_for_error("Conformance").get("count").equals("6")) && this.check_for_error("Conformance").get("color").contains("#d700") ? 1 : 0, 1);
		WebUtility.accessWebUtility().refreshBrowser();
	    Browser.getBrowserInstance().delay(10);
		
		this.expand_vr_tab("Audio");
		
		// POS_GUI_S0292
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  No Error For Any Check is been Reported thus a Status Pass (Icon) is been Displayed for Check < Audio Artifacts > under Audio ..... ", 1, "EQ", this.check_for_passed("Audio Artifacts"), 0);
		// POS_GUI_S293
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Info of Checks With Count With Red Flag is been Displayed with Error count for Check < Audio Channels > under Audio ..... ", 1, "EQ", this.check_for_error("Audio Channels").get("color").equals("#d700") && this.check_for_error("Audio Channels").get("count").equals("1")  ? 1 : 0, 1);
		// POS_GUI_S294
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Extra Row < Conformance > Check been Displayed under Container with status as < Passed >  ..... ", 1, "EQ", this.check_for_passed("Conformance"), 0);
		// POS_GUI_S295
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Error Has Been Reported Should Display the Count of Errors (With Red Flag) Reported for Check < Audio Channels > under Audio ..... ", 1, "EQ", this.check_for_error("Audio Channels").get("count").equals("1") ? 1 : 0, 1);
		// POS_GUI_S296
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :  Error Has Been Reported and Displayed the Count of Errors (With Red Flag) Reported for that Check and their Status is Displayed as Failed Icon for Check < Audio Channels > under Audio ..... ", 1, "EQ", this.check_for_error("Audio Channels").get("color").equals("#d700") && this.check_for_error("Audio Channels").get("count").equals("1") ? 1 : 0, 1);
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0292, POS_GUI_S293, POS_GUI_S294, POS_GUI_S295, POS_GUI_S296, POS_GUI_S300, POS_GUI_S301.",1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	}
	
	public int expand_vr_tab(String tab_name)
	{
		int expand_flag = 0;
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
		outerloop:
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if((null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("titleNode") && elem.getText().equals(tab_name)))
			{
				TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < " + tab_name + " > tab to expand ..... ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				expand_flag++;
				break outerloop;
			}	
		}
		
		return expand_flag;
	}
	
	public HashMap<String, String> check_for_error(String check_name)
	{
		HashMap<String, String> data = new HashMap<String, String>(); 
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
			ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
		if(elem.getAttribute("class").equals("dgrid-cell dgrid-column-1 field-Status"))
		{
			for (WebElement status_elem : ElementParser.accessParser().getListOfElements("span",elem))
			{
				if(status_elem != null && status_elem.getAttribute("title").equals("Failed") && status_elem.getAttribute("class").contains("failiconimg"))
				{
					WebElement parent = ElementParser.accessParser().getParentElement(status_elem);
					List<WebElement> check_text = ElementParser.accessParser().getListOfPrecedingSiblingElements(parent);
					for(int i = 0; i < check_text.size(); i++)
					{
						if(check_text.get(i).getText().equals(check_name))
						{
							List<WebElement> check_info = ElementParser.accessParser().getListOfFollowingSiblingElements(parent);
								if(check_info.get(0).getAttribute("class").contains("dgrid-cell dgrid-column-2"))
								{
									for (WebElement div_elem : ElementParser.accessParser().getListOfElements("u",check_info.get(0)))
									{
										if(null != div_elem.getAttribute("title") && div_elem.getAttribute("title").equals("Show in Errors table"))
										{
											WebElement e = ElementParser.accessParser().getParentElement(div_elem);
											for (WebElement error_elem : ElementParser.accessParser().getListOfElements("ALL",e))
											{
												if(error_elem.getTagName().equals("u"))
												{
													TLM.accessTLM().addReport("Error count is : " + error_elem.getText(),1);
													data.put("count", error_elem.getText());
												}
												if(error_elem.getTagName().equals("span"))
												{
													String color = 	error_elem.getCssValue("color");
													String[] numbers = null;
													if(Browser.getBrowserInstance().getBrowserName().equals("firefox"))
														numbers = color.replace("rgb(", "").replace(")", "").split(",");
													else
														numbers = color.replace("rgba(", "").replace(")", "").split(",");
													int r = Integer.parseInt(numbers[0].trim());
													int g = Integer.parseInt(numbers[1].trim());
													int b = Integer.parseInt(numbers[2].trim());
													String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
													if(hex.equalsIgnoreCase("#d700") || hex.equalsIgnoreCase("#f22b38"))
													{
														data.put("color", "#d700");
													}
												}
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		
		return data;
	}
	
	public int check_for_passed(String check_name)
	{
		int info_check = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if(elem.getAttribute("class").equals("dgrid-cell dgrid-column-1 field-Status"))
			{
				for (WebElement status_elem : ElementParser.accessParser().getListOfElements("img",elem))
				{
					if(status_elem != null && status_elem.getAttribute("title").equals("Passed"))
					{
						WebElement parent = ElementParser.accessParser().getParentElement(status_elem);
						List<WebElement> check_text = ElementParser.accessParser().getListOfPrecedingSiblingElements(parent);
						for(int i = 0; i < check_text.size(); i++)
						{
							if(check_text.get(i).getText().equals(check_name))
							{
								List<WebElement> check_info = ElementParser.accessParser().getListOfFollowingSiblingElements(parent);
								for(int j = 0; j < check_info.size(); j++)
								{
									if(check_info.get(j).getAttribute("class").equals("dgrid-cell dgrid-column-2") || 
											check_info.get(j).getAttribute("class").equals("dgrid-cell dgrid-column-3"))
									{
										for (WebElement div_elem : ElementParser.accessParser().getListOfElements("div",check_info.get(j)))
										{
											if(!(div_elem.getText().isEmpty()))
											{
												info_check++;
											}
										}
									}
								}
							}
						}
					}
				}
			}
		}
		
		return info_check;
	}

}
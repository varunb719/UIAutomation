package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0095 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that selected error in VR is shown in Yellow color.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0095");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_C_0095(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {

		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP4Streams/madonna.mp4";
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("QuickTime MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Again Schedule a file. **/
		
		//Clicking on The Checbox which will select all files in the monitor task page
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("madonna.mp4");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		// Perform the actions on new window
		ElementParser parser1 = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb3 = parser1.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb3)){
			if(elem.getText()!= null && elem.getText().equals("Video Description")){
				elem.click();
				break;  
			}
		}
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		int flag = 0;
		ElementParser parser2 = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb4 = parser2.getElementObj();
		outer:for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb4)){
			if(elem.getAttribute("class")  != null && elem.getAttribute("class").equals("dgrid-row dgrid-row-even ui-state-default dgrid-row-selected") 
					&& elem.getText().contains("Video Description")){
								String color = 	elem.getCssValue("background-color");
								String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
								int r = Integer.parseInt(numbers[0].trim());
								int g = Integer.parseInt(numbers[1].trim());
								int b = Integer.parseInt(numbers[2].trim());
								String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
								TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Color : "+hex, 1);
								if(hex.equalsIgnoreCase("#f7f7f7") || hex.equalsIgnoreCase("#534b78")){
									flag = 1;
									break outer;
									
								}
						}
					}
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : The color of the background changes to yellow ", 1, "EQ", flag, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0095 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}

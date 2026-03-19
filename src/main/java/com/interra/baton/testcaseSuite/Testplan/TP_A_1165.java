package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1165 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Test that in case user select the auto mode of action safe area check then on user defined area , no errors should be reported");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1165");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1165(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		
		    SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TP_A_1165");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> arr1 = new ArrayList<String>();
			ArrayList<String> arr2 = new ArrayList<String>();
			ArrayList<String> arr3 = new ArrayList<String>();
			ArrayList<String> arr4 = new ArrayList<String>();
			ArrayList<String> arr5 = new ArrayList<String>();
			arr1.add("Containers");
			arr2.add("Elementary Video Formats");
			arr3.add("Elementary Audio Formats");
			ElementeryFormats.put("Containers",arr1);
			ElementeryFormats.put("Elementary Video Formats",arr2);
			ElementeryFormats.put("Elementary Audio Formats",arr3);
		    Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		    Testplan.accessTestplan().openTestplan("TP_A_1165");
			Testplan.accessTestplan().selectTestplanSection("Video Quality");
			Testplan.accessTestplan().clickOnCheckName("Action Safe Area");
			TestplanNew.accessTestplanNew().setCheckForFeature("ActionSafeArea");
			TestplanNew.accessTestplanNew().openRelatedSettings();
			
			Browser.getBrowserInstance().delay(3);
			WebElement el =TestplanNew.accessTestplanNew().getRestrictionElementByName("actionsafe");
			SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
			
			TestplanNew.accessTestplanNew().overrideConformanceChecksMode("Custom");


			
			Browser.getBrowserInstance().delay(3);
			TestplanNew.accessTestplanNew().clickOnSaveChanges();
			
			Testplan.accessTestplan().openTestplan("TP_A_1165");
			Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
				
			
			TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Define Slate Layout");
			
			// Add new slate layout
			WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
			for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
				if (eleinner.getAttribute("class") != null
						&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
					break;
				}
			}
			/*** TP_A_0823**/
			elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
			outer:for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
				if (eleminner.getAttribute("class") != null
						&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer")
						&& eleminner.isDisplayed()) {
					for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
						if (ele_input.getAttribute("title") != null
								&& ele_input.getAttribute("title").equals("Slate name")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input,"abc") ==1 ? 1: 0,1);
							flag++;
							break;
						} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 03 in field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input,"03") ==1 ? 1: 0,1);
	     					flag++;
							break;
						} else if (ele_input.getAttribute("title") != null
	 							&& ele_input.getAttribute("title").equals("mm")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 03 in min field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input,"03") ==1 ? 1: 0,1);
							flag++;
							break;
						} else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 0 in sec field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input,"00") ==1 ? 1: 0,1);
							flag++;
							break;
							/** TP_A_823**/
						} else if (ele_input.getAttribute("title") != null
								&& ele_input.getAttribute("title").equals("msec")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value asd in msec field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, "000")== 1? 1 : 0,1);
							break outer;

						}
					}

				}
			}
			Browser.getBrowserInstance().delay(3);

			TestplanNew.accessTestplanNew().clickOnSaveChanges();
			// Will chnage - verify task 
					/** Schedule file. **/
			
			String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + 
					File.separator + "Baton Customer"+ File.separator+ "JIRA"+File.separator+
					"Imagion"+ File.separator+"BSP-2457"+File.separator+
					"01200942_Imagion_Allgemein_DubCardend_BONUS_DE_169_1080_p_25_ProRes422HQ_TC01405806.mov";
			
			System.out.println(FilePath1);	
			HashMap<String, String> taskMap = new HashMap<>();
			taskMap.put("media_file", FilePath1);
	        taskMap.put("priority", "High");
	        taskMap.put("test_plan", "TP_A_1165");
	        taskMap.put("needed_cores", "4");
			RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

			
			/** Wait for Task to schedule. **/
			MonitorTask.accessMonitorTask().waitForTaskFinished();
	
			/** VALIDATION: No Action Safe Area error should be visible **/

			Browser.getBrowserInstance().delay(20);
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("01200942_Imagion_Allgemein_DubCardend_BONUS_DE_169_1080_p_25_ProRes422HQ_TC01405806.mov");
			
			HashMap<String, HashMap<String, HashMap<String, String>>> allErrors =
			        VerificationReport.accessVerificationReport().getAllErrors();

			boolean actionSafeErrorFound = false;

			// Scan all error messages
			for (String category : allErrors.keySet()) {
			    for (String checkName : allErrors.get(category).keySet()) {

			        String synopsis = allErrors.get(category).get(checkName).get("synopsis");

			        if (synopsis != null) {

			            boolean exactMatch = synopsis.contains("Content outside the Action Safe Area detected.");

			            boolean wordMatch = synopsis.toLowerCase().contains("action safe area");

			            if (exactMatch || wordMatch) {
			                actionSafeErrorFound = true;
			                break;
			            }
			        }
			    }
			    if (actionSafeErrorFound) break;
			}

			TLM.accessTLM().addReport("Validation: No Action Safe Area error should be reported", 1, "EQ", actionSafeErrorFound ? 0 : 1, 1);

			
			
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_A_1165 ] : Clean state execution initiated for TP_A_1165.  ",1); 
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1165", null);
			RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	  
		
	  }	
	


}

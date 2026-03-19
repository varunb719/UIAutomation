package com.interra.baton.testcaseSuite.VerificationReport;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0235 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Eyeball QC Error if timecodes provided in frameindex.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0235");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_F_0235 (Browser browser) {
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
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0235", 1);
		ReportTemplates.accessReportTemplates().addNewReportTemplate("New VR_F_0235");
		ReportTemplates.accessReportTemplates().openReportTemplate("New VR_F_0235");
		TreeMap<String, TreeMap<String, ArrayList<String>>> maps = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");	
		List.add("Description");	
		insidemap.put("Current Columns",List);
		List1.add("Frame Index");
		insidemap.put("Time Code Format",List1);	
		maps.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("New VR_F_0235", maps); 
		/** Schedule a file from shared location. */
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SharedPath + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** To open the VR. */
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("trailer.gxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("New VR_F_0235");
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);

		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Dropout");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "15");
		map.put("End Time:", "20");
		map.put("Synopsis:", "The check specified on the Audio Content Type for AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");
		this.objBrowser.setAPIStepMark(1);
		addManualError("LPCM Audio (ID=1)", map);

		Browser.getBrowserInstance().delay(20);

		HashMap<String, HashMap<String, HashMap<String, String>>> map1 = VerificationReport.accessVerificationReport()
				.getSpecificNodeErrors("LPCM Audio (ID=1)",0);

		int flag = 0;
		for (int i = 0; i < map1.get("LPCM Audio (ID=1)").size(); i++) {
			if (null != map1.get("LPCM Audio (ID=1)").get(String.valueOf(i + 1))) {
				if (map1.get("LPCM Audio (ID=1)").get(String.valueOf(i + 1)).get("description")
						.contains("Error for Audio")) {
					flag++;
				}
				if (map1.get("LPCM Audio (ID=1)").get(String.valueOf(i + 1)).get("selectedStartTimeCode")
						.contains("15")) {
					flag++;
				}
				if (map1.get("LPCM Audio (ID=1)").get(String.valueOf(i + 1)).get("selectedEndTimeCode")
						.contains("20")) {
					flag++;
				}
			}
		}

		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Manual Error successfully added for the Audio Quality.... ",
				1, "EQ", (flag == 3) ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		/** Delete new report. **/
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("New VR_F_0235");
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_F_0235", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		ReportTemplates.accessReportTemplates().deleteReportTemplate("New VR_F_0235");
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");		
		insidemap.put("Current Columns",List);
		List1.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format",List1);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
	}
	
	
	public void addManualError(String node, Map<String, String> map) {


		this.objBrowser.objTLM.addReport("[ REPORT | ALB ]: This API is used to add manual error ... ", 1);
		int count = 0;
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals(node)) {
				System.out.println(elem.getAttribute("trackname"));
				for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
					if (null != elm.getAttribute("class")
							&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
						elm.click();
						try{
							elm.click();
						}catch(Exception e){}
						
						TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the track icon", 1);
						break outer;
					}
				}
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains("Add error")) {
				elm.click();
				TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on Add Error", 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String key : map.keySet()) {
			System.out.println("KEY IS ::: " + key);
			if (key.equals("Item:")) {
				int flag = 0;
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains("Item:")) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (elm.getAttribute("class").contains("dijitDownArrowButton")) {
								WebUtility.accessWebUtility().clickElement(elm);
								flag = 1;
								break outer;
							}
						}
					}
				}
				if (flag == 1) {
					WebElement form1 = ElementParser.accessParser().processElementAsForm("LISTBOX").getElementObj();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form1)) {
						System.out.println();
						if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option")
								&& (elem.getText().contains(map.get(key)))) {
							elem.click();
							count++;
							break;
						}
					}
				}
			}

				if (key.equals("Severity:")) {
					int flag3 = 0;
					outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
						if (elem.getText().contains("Severity:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("select",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								if (null != elm.getAttribute("name") && elm.getAttribute("name").contains("errSeverity")) {
									WebUtility.accessWebUtility().clickElement(elm);
									flag3 = 1;
									break outer;
								}
							}
						}
					}
					if (flag3 == 1) {
						WebDriver driver = Browser.getBrowserInstance().getDriverInstance();
						WebElement form3 = driver.findElement(By.xpath("//div[@class='templateselect']"));
						for (WebElement elem : ElementParser.accessParser().getListOfElements("option", form3)) {
							if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option")
									&& (elem.getText().contains(map.get(key)))) {
								elem.click();
								System.out.println("SUCCESSFULLY SELECTED !!!!!! ");
								count++;
								break;
							}
						}
					}
				}
			int flag = 0;
			if (key.equals("Synopsis:")) {
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains("Synopsis:")) {
						for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL",
								ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
							if (elm.getTagName().equals("input") && null != elm.getAttribute("placeholder")
									&& elm.getAttribute("placeholder").contains("Synopsis...")) {
								elm.click();
								flag = 1;
							}
							if (flag == 1) {
								for (WebElement elm1 : ElementParser.accessParser().getListOfElements("span",
										ElementParser.accessParser().processElementAsForm("DROPDOWN_MENU")
												.getElementObj())) {
									if (elm1.getText().contains(map.get(key))) {
										elm1.click();
										flag = 2;
										count++;
										System.out.println("successfully selected the synopsis");
										break;
									}
								}
							}
							if (flag == 2) {
								break outer;
							}
						}
					}
				}

			}
			if (!(key.contains("Track:")) && !(key.contains("Item:")) && !(key.contains("Severity:"))
					&& !(key.contains("Synopsis:"))) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", popup)) {
					if (elem.getText().contains(key)) {
						if (key.contains("Start Time:") || key.contains("End Time:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								if (null != elm.getAttribute("type") && elm.getAttribute("type").contains("text")) {
									elm.clear();
									elm.sendKeys(map.get(key));
									count++;
									break;
								}
							}
						}
						if (key.contains("Description:") || key.contains("Comment:")) {
							for (WebElement elm : ElementParser.accessParser().getListOfElements("textarea",
									ElementParser.accessParser().getListOfFollowingSiblingElements(elem).get(0))) {
								elm.sendKeys(map.get(key));
								count++;
								break;
							}
						}
					}
				}
			}
		}
//		if(objBrowser.isAPIStepMarkPresent(1)){
//			System.out.println("Click on add error button.");
//			WebUtility.accessWebUtility().selectPopupFormButton(popup, "addErrorBtn");
//			return;
//		}
			WebUtility.accessWebUtility().selectPopupFormButton(popup, "addErrorBtn");
			WebUtility.accessWebUtility().selectPopupFormButton(popup, "okBtn");
			VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

	}
}

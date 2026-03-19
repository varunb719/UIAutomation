package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J436 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder Audio Tracks when Program Channel"
				+ "Configuration has Been specified for a file.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J436");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J436(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J436.", 1);
		String projectfolderpath = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);


		/*** Create a new Test Plan from Scratch and enable logs for “Audio Channel”,
		 * “Audio Track Layout” checks. ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "POS_GUI_J436");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist3.add("Elementary Audio Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().selectTestplanSection("Audio Description");

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		map.put("Audio Channels", value);
		value.add("Log");
		map.put("Channel Configuration", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		/*** Go to Test Plan settings > Audio Settings > Override the setting “Combine all Tracks” ***/
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();

		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='CombineAllTracks']"));
		js.executeScript("arguments[0].scrollIntoView();", we);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Combine All Tracks");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);

		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Combine All Tracks"), 1);

		/*** Now define the “Audio Program Configuration” of 16 Channels as below and Save the changes:
Program of 8 channels: L,R,C,LFE,SL,SR,BL,BR
Program of 2 channels: L,R
Program of 6 channels: L,R,C,LFE,SL,SR ***/
		js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();

		we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='AudioProgramConfiguration']"));
		js.executeScript("arguments[0].scrollIntoView();", we);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Program Configuration");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define program configuration");

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("16");

		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElement("Define program configuration").findElement(By.xpath(".//following::span[@class='dijitReset dijitInline dijitButtonNode'][1]")));

		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Define new logical program with: ");

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("8");
		
		Browser.getBrowserInstance().delay(1);

		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElement("actual channels").findElement(By.xpath(".//following::span[@class='dijitReset dijitInline dijitButtonNode'][1]")));

		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Define new logical program with: ");

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("2");

		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElement("actual channels").findElement(By.xpath(".//following::span[@class='dijitReset dijitInline dijitButtonNode'][1]")));

		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Define new logical program with: ");

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("6");

		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElement("actual channels").findElement(By.xpath(".//following::span[@class='dijitReset dijitInline dijitButtonNode'][1]")));

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		
		Browser.getBrowserInstance().delay(10);

		/*** Schedule the file given in the input. ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("POS_GUI_J436");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams"
				+ "\\MP4Streams\\MOV\\MTV\\CC\\MOV_with_caption_track.mov");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/*** Make sure that the Audio Track Layout has been applied to the verified file and Observe ***/
		VerificationReport.accessVerificationReport().openVRInNewWindow("MOV_with_caption_track.mov");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");

		int flag = 0;
		for(WebElement elem : SuiteUtility.accessSuiteUtility().getSpanElement("LPCM Audio").findElements(By.xpath(".//following::span[@role='treeitem']"))){
			System.out.println(elem.getText());
			if(elem.getText().contains("Program (ID=1)") || elem.getText().contains("Program (ID=2)") || elem.getText().contains("Program (ID=3)"))
				flag++;
		}
		
		int flag2 = 0;
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Expand All"));
		Browser.getBrowserInstance().delay(1);
		for(WebElement elm : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//th[text()='Channel Count']//following::span[1]"))){
			System.out.println(elm.getText());
			if(elm.getText().contains("8") || elm.getText().contains("2") || elm.getText().contains("6"))
				flag2++;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : 3 Programs under LPCM Audio (ID 3) will be formed "
				+ "Program (ID 1) – Channel Count 8, Program (2) – Channel Count 2 , Program (ID 3) – Channel Count 6.", 1, "EQ",
				(flag==3 && flag2==3)?1:0, 1);

		/*** Schedule all the files given in input with the
above created Test Plan and Observe
The Project Folder created in “C:\batonSites\CheckerServer\projects” : ***/
//		String projectfolderpath = "C:\\\\Baton\\\\projects";
		
		File ff1[] = null;
		File f1 = new File(projectfolderpath);
		if (f1.isDirectory()) {
			ff1 = f1.listFiles();
		}

		int flag1 = 0;
		for(File fff : ff1){
			if(fff.toString().contains("in-process")){
				System.out.println("in-process folder");
			}else{
				System.out.println(fff+"\\metadata.xml");
				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

				try {
					dbf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);

					DocumentBuilder db = dbf.newDocumentBuilder();

					try {
						Document doc = db.parse(new File(fff+"\\metadata.xml"));

						doc.getDocumentElement().normalize();

						NodeList list = doc.getElementsByTagName("Video");
						NodeList list1 = doc.getElementsByTagName("Audio");

						for (int temp = 0; temp < list.getLength(); temp++) {
							Node node = list.item(temp);
							if (node.getNodeType() == Node.ELEMENT_NODE) {
								Element element = (Element) node;
								NamedNodeMap attrs = node.getAttributes();
								for (int i=0; i<attrs.getLength(); i++) {
									if(attrs.item(i).getNodeName().contains("TrackSize"))
										flag1++;
								}
							}
						}
						for (int temp = 0; temp < list1.getLength(); temp++) {
							Node node = list1.item(temp);
							if (node.getNodeType() == Node.ELEMENT_NODE) {
								Element element = (Element) node;
								NamedNodeMap attrs = node.getAttributes();
								for (int i=0; i<attrs.getLength(); i++) {
									if(attrs.item(i).getNodeName().contains("TrackSize"))
										flag1++;
								}
							}
						}
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				} catch (ParserConfigurationException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : A new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder For Video and Audio Tracks when"
				+ "A file has been verified.", 1, "EQ",
				flag1==2?1:0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J436", 1);

		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_J436");

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}

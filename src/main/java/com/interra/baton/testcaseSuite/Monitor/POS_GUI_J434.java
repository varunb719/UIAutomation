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
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J434 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder For Video and Audio Tracks when"
				+ "IMF, DCP files has been verified by enabling and disabling the new"
				+ "Test Plan Setting “Analyze each essence file separately”");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J434");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J434(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J434.", 1);
		String projectfolderpath = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);

		/*** Create a new Test Plan from Scratch and in Test Plan settings
		 * > Container Settings Enable the setting “Analyze each essence file separately ”. ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "POS_GUI_J434");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");

		Browser.getBrowserInstance().delay(1);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Analyze each essence file separately");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);

		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze each essence file separately"), 1);

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");

		/*** Schedule IMF/DCP files with the above created Test Plan  ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("POS_GUI_J434");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\"
				+ "TestStreams\\IMFStreams\\GIC_IMF_Registry_YUV422_videorg_20140114\\dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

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

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);

		/*** Now open the test plan again and in Testplan setting >
Container Settings disable The setting “Analyze each essence file separately”. ***/
		Testplan.accessTestplan().openTestplan("POS_GUI_J434");
		
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");

		Browser.getBrowserInstance().delay(1);

		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze each essence file separately"), 0);

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("POS_GUI_J434");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\"
				+ "TestStreams\\IMFStreams\\GIC_IMF_Registry_YUV422_videorg_20140114\\dd4c95a0-bbd5-40cb-a8c4-7a7beada2f16_pkl.xml");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/*** Schedule IMF/DCP files with the
above created Test Plan in both single and multi core and Observe
The Project Folder created in “C:\batonSites\CheckerServer\projects” ***/
		projectfolderpath = "C:\\Baton\\projects";

		File ff2[] = null;
		File f2 = new File(projectfolderpath);
		if (f2.isDirectory()) {
			ff2 = f2.listFiles();
		}

		int flag2 = 0;
		for(File fff : ff2){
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
										flag2++;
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
										flag2++;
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

		System.out.println(flag1);
		System.out.println(flag2);

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : A new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder For Video and Audio Tracks.", 1, "EQ",
				(flag1==2 && flag2==2)?1:0, 1);

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J434", 1);
		String projectfolderpath = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_J434");

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}

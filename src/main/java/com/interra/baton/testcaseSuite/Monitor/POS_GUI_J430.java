package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J430 {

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
				+ "A file has been verified in both single and multi core."
				+ "Verify that the new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder when elementary audion and video files "
				+ "Has been verified."
				+ "Verify that the new “TrackSize” field has been reported in Metadata"
				+ "file dumped in a Project Folder For Video and Audio Tracks when"
				+ "A file has been Profiled.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J430, POS_GUI_J431, POS_GUI_J432");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J430(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J430.", 1);
		String projectfolderpath = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);

		/*** Schedule all the files in both single and multi core ***/
		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MXFStreams\\10 minutes.mxf";
		String Path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MP4Streams\\button.mp4";
		String Path3 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\IMF\\PKL_472d18cd-3db1-40e6-ae08-7102ca4fecb3.xml";
		String Path4 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\IMF\\CPL_27e38074-694b-472b-bf98-7bcb0df6a146.xml";
		String Path5 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\BatonQA\\StreamsforPriorityRegression\\PackageFormat\\CPL\\BedtimeStories\\CPL_d0abc0fe-cb76-46df-be04-25b7927ad860.xml";

		Folders.accessFolders().scheduleTaskWithCore(Path1, "Global Test Plan", "Normal", "1");
		Folders.accessFolders().scheduleTaskWithCore(Path2, "Global Test Plan", "Normal", "2");
		Folders.accessFolders().scheduleTaskWithCore(Path3, "Global Test Plan", "Normal", "3");
		Folders.accessFolders().scheduleTaskWithCore(Path4, "Global Test Plan", "Normal", "4");
		Folders.accessFolders().scheduleTaskWithCore(Path5, "Global Test Plan", "Normal", "4");

		MonitorTask.accessMonitorTask().waitForTaskFinished();

//		String projectfolderpath = "C:\\batonSites\\CheckerServer\\projects";
		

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
				+ "A file has been verified in both single and multi core.", 1, "EQ",
				flag1==15?1:0, 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);

		/*** POS_GUI_J431 starts here ***/
		
		Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\H264Bitstreams\\BitStreams\\BA_MW_D_AUD_MW_D.264";
		Path2 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\H264Bitstreams\\BitStreams\\AUD_MW_B_flwr.264";
		Path3 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\AAC\\Extra\\L10_88200.wav";
		Path4 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\AAC\\Extra\\L5_8000.wav";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path2);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path3);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path4);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();

//		projectfolderpath = "C:\\batonSites\\CheckerServer\\projects";
	    projectfolderpath = "C:\\Baton\\projects";

		File ff2[] = null;
		f1 = new File(projectfolderpath);
		if (f1.isDirectory()) {
			ff2 = f1.listFiles();
		}

		flag1 = 0;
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
				+ "A file has been verified in both single and multi core.", 1, "EQ",
				flag1==4?1:0, 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);

		/* POS_GUI_J432 starts here */
		
		/*** Profile all the files given in input and Observe the ***/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path1);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}

		parameters = new Vector();
		parameters.addElement(Path2);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		parameters = new Vector();
		parameters.addElement(Path3);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		parameters = new Vector();
		parameters.addElement(Path4);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		parameters = new Vector();
		parameters.addElement(Path5);
		try{
			AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		
		Profiler.accessProfiler().waitForTaskFinished();
		
//		projectfolderpath = "C:\\batonSites\\CheckerServer\\projects";
	    projectfolderpath = "C:\\Baton\\projects";

		File ff3[] = null;
		f1 = new File(projectfolderpath);
		if (f1.isDirectory()) {
			ff3 = f1.listFiles();
		}

		flag1 = 0;
		for(File fff : ff3){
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
				+ "file dumped in a Project Folder For Video and Audio Tracks when a file has been Profiled.", 1, "EQ",
				flag1==6?1:0, 1);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J430", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();

	}

}

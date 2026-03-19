package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_A025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that content location id is coming in bvr for all types of content locations.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A025");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_A025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A025 ..... ", 1);
		
		
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		Object id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
		String bvrPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr";
		String idinBVR = this.getContentLocationID(bvrPath);
		String contentLocationID = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation(), null);
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A025 ] : Content Location ID is present in BVR For Shared Location", 1, "EQ",(contentLocationID.equals(idinBVR)) ? 1 : 0 , 1);
		
		Path =SuiteUtility.accessSuiteUtility().getFTPLocation() +"/TestStreams/GXFStreams/Profile.gxf";
		taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "BVR");
		bvrPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(Path).getName() + ".bvr";
		idinBVR = this.getContentLocationID(bvrPath);
		contentLocationID = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(SuiteUtility.accessSuiteUtility().getFTPLocation().replace("/BatonDump/", ""), null);
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A025 ] : Content Location ID is present in BVR For FTP Location", 1, "EQ",(contentLocationID.equals(idinBVR)) ? 1 : 0 , 1);
		
		
		
//		Register S3 Location
		
		String s3path = "s3://"+Configuration.accessConfiguration().getS3LocationCredentials("accesskey")+"/smallfilebtn";
		/* Delete existing Content Location */
		ArrayList<String> locationArr = new ArrayList<String>();
		locationArr.add(s3path);
		RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		/** S storage Location.*/
		map.put("Name *", "S31");
		map.put("Secret Access Key *", Configuration.accessConfiguration().getS3LocationCredentials("secretkey"));
		map.put("Access Key Id *", Configuration.accessConfiguration().getS3LocationCredentials("accesskey"));
		map.put("Bucket Name *", "smallfilebtn");
		map.put("Account Type *", "S3");
		/** Register a Shared location */
		RestApiCaller.accessRestApiCaller().registerContentLocation("S3", map, null);
		
		
		taskMap = new HashMap<>();
		taskMap.put("media_file", s3path+"/CLID/2232.mxf");
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan");
        taskMap.put("needed_cores", "1");
		id = RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		System.out.println("ID is >>> " + id);
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(10);
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(s3path+"/CLID/2232.mxf", "BVR");
		 bvrPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(s3path+"/CLID/2232.mxf").getName() + ".bvr";
		 idinBVR = this.getContentLocationID(bvrPath);
		 contentLocationID = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(s3path, null);
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_A025 ] : Content Location ID is present in BVR For S3 Location.", 1, "EQ",(contentLocationID.equals(idinBVR)) ? 1 : 0 , 1);
		
		
		
	}
	
	private String getContentLocationID(String filePath) {
		String id = "";
		try {
            File file = new File(filePath);

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setNamespaceAware(false);
            factory.setIgnoringComments(true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(file);
            document.getDocumentElement().normalize();

            NodeList list = document.getElementsByTagName("contentLocation");

            if (list.getLength() > 0) {
                Element contentLocation = (Element) list.item(0);

                // Case 1: id is an attribute
                if (contentLocation.hasAttribute("id")) {
                    id = contentLocation.getAttribute("id");
                    System.out.println("ID (attribute): " + id);
                }

                // Case 2: id is inside the tag text
                String text = contentLocation.getTextContent();
                System.out.println("ContentLocation value: " + text);

                // Example: extract id=123 from text
                String idFromText = text.replaceAll(".*id=([0-9]+).*", "$1");
                System.out.println("ID (from text): " + idFromText);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
		
		return id;
	}
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A025 ..... ", 1);
		String s3path = "s3://"+Configuration.accessConfiguration().getS3LocationCredentials("accesskey")+"/smallfilebtn";
		/* Delete existing Content Location */
		ArrayList<String> locationArr = new ArrayList<String>();
		locationArr.add(s3path);
		RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	}
}
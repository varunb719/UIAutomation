package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.XmlUtils;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1167 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Added log for \"SHA1 Value\" under container description."
				+ "Import previous version testplan then validate Added log \"SHA1 Value\" under container description."
				+ "Create profiler testplan then validate Added log \"SHA1 Value\" under container description");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1167,TP_A_1168,TP_A_1169");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1167(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
			this.objBrowser.objTLM.addReport(" [ MESS | TP_A_1167 | TP_A_1168  | TP_A_1169] : Execute state execution initiated for TP_A_1167 |  TP_A_1168  | TP_A_1169.  ",1); 
		    SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TP_A_1167");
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
		
		    Testplan.accessTestplan().openTestplan("TP_A_1167");
			Testplan.accessTestplan().selectTestplanSection("Container Description");
			ArrayList<String> FeatureList = new ArrayList<String>();
			FeatureList.add("SHA1 Value");
			HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : SHA1 Value Log and Check features . ", 1, "EQ",
					(data.get("SHA1 Value").get("Log").equals("OFF") &&  data.get("SHA1 Value").get("Check").equals("---")) ? 1:0 ,1);			
			int SHA1LogVal = TestplanNew.accessTestplanNew().setLogForFeature("SHA1");		
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			TLM.accessTLM().addReport("[TP_A_1167] Validate SHA1 Value LOG Value done",	 1, "EQ",	 SHA1LogVal ,	    1		);
			String xmlFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
			String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;		     
			     
			File newFile = new File(xmlFilePath);
			File newPDFFilePath  =  new File(pdfFilePath);
			if (newFile.isDirectory()) {
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : xmlFilePath  is already exist.", 1);
			} else {
				newFile.mkdir();
				newPDFFilePath.mkdir();
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : xmlFilePath  is created.", 1);
			}
			
			
			RestApiCaller.accessRestApiCaller().getxmlOfTestplan("TP_A_1167",xmlFilePath , null);
			RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_A_1167",pdfFilePath , null);
			
			String pdfPath = pdfFilePath + "\\TP_A_1167.pdf";
			String pdfdata = null;
			try {
				pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(pdfdata.contains("Log: SHA1 Value"));	
			TLM.accessTLM().addReport("[TP_A_1167] Validate SHA1 Value LOG Value done",	 1, "EQ",	 pdfdata.contains("Log: SHA1 Value") ?1:0 , 1		);
			
			String XMLFile = xmlFilePath + "\\TP_A_1167.xml";
            Document doc = null;
			try {
				doc = XmlUtils.loadXml(XMLFile);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
			
			HashMap<String, String> attr = new HashMap<>();
			attr.put("name", "SHA1");
			attr.put("label", "SHA1 Value");
			boolean exists = XmlUtils.containsTagWithAttributes(doc, "item", attr);

			TLM.accessTLM().addReport("[TP_A_1167] Validate SHA1 Value item exists in Container Description - PDF and XML",1, "EQ",exists && pdfdata.contains("SHA1") ? 1 : 0,
			    1
			);
			
			

			//TP_A_1168 - - TP name is TP_A_1167
			Testplan.accessTestplan().RemoveAndImportTestPlan("TP_A_1167");
		
			Testplan.accessTestplan().openTestplan("TP_A_1167");
			Testplan.accessTestplan().selectTestplanSection("Container Description");
			FeatureList.add("SHA1 Value");
			data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
			TLM.accessTLM().addReport(" [ REPORT | Testcase | TP_A_1168] : SHA1 Value Log and Check features after import . ", 1, "EQ",
					(data.get("SHA1 Value").get("Log").equals("ON") &&  data.get("SHA1 Value").get("Check").equals("---")) ? 1:0 ,1);
			
			
			// TP_A_1169
			String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			RestApiCaller.accessRestApiCaller().createProfiles(Path + "/MXFStreams/MediaSet/Test Baton VSS.mxf", null);
			Profiler.accessProfiler().waitForTaskFinishedusingAPI();
			Profiler.accessProfiler().gotoProfiler();
			ArrayList<String> list= new ArrayList<String>();
	      	list.add("Test Baton VSS.mxf");
	      	
			Profiler.accessProfiler().generateProfiledTestPlan(list,"TP_A_1169");
			
			Navigator.navigateTo("PLANNER");
			Testplan.accessTestplan().openTestplan("TP_A_1169");
			
			Testplan.accessTestplan().selectTestplanSection("Container Description");
			FeatureList = new ArrayList<String>();
			FeatureList.add("SHA1 Value");
			data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
			TLM.accessTLM().addReport(" [ REPORT | Testcase | TP_A_1169] : SHA1 Value Log and Check features . ", 1, "EQ",
					(data.get("SHA1 Value").get("Log").equals("OFF") &&  data.get("SHA1 Value").get("Check").equals("---")) ? 1:0 ,1);			
		
			
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_A_1167 | TP_A_1168  | TP_A_1169] : Clean state execution initiated for TP_A_1167 |  TP_A_1168  | TP_A_1169.  ",1); 
		try {
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1169", null);
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1167", null);
		String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	  }	
	


}

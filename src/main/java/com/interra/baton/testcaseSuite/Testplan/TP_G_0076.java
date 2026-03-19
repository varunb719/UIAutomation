package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.XmlUtils;

public class TP_G_0076 {
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify PSE Guidelines is added under related setting of check PSE Video Flash and “ITU-R BT.1702 2018(v1.0)” is default value on creating test plan from scratch.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0076");
		attributeMap.put("SVN_REVISION", "89379");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0076(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***  Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		int flag =0;
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0076 ]",1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
		WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
		WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
		DescriptionValues.put("Name:", "TP_G_0076");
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
		
		  Testplan.accessTestplan().openTestplan("TP_G_0076");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("PSE Guidelines", 1);
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		if(popup.findElements(By.xpath("//tr[contains(@aria-label,'ITU-R BT.1702 2018 (v1.0)') and @aria-selected='true']")).size()==1)
			flag=1;
//		TLM.accessTLM().addReport("Verified the value ITU-R BT.1702 2018 (v1.0) selected by default in PSE Guidelines ", 1, "EQ", 1, flag);
		
		TLM.accessTLM().addReport("The value ITU-R BT.1702 2018 (v1.0) being selected by default has been validated in the dropdown", 1, "EQ", flag, 1);
		
		String xmlDir = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT" ;	      
	    RestApiCaller.accessRestApiCaller().getxmlOfTestplan("TP_G_0076", xmlDir, null);
	    String XMLFile = xmlDir + "\\TP_G_0076.xml";
        Document doc = null;
		try {
			doc = XmlUtils.loadXml(XMLFile);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	    HashMap<String, String> attr = new HashMap<>();
		attr.put("complex_value_type", "PSEGuidelinesAndFlashDetection");
		attr.put("label", "PSE Guidelines");
		attr.put("name", "PSEGuidelinesDetection");
		attr.put("restriction", "{\"PSEGuidelines\":\"BT_17022018\",\"FlashDetection\":\"v1.0\"}");
		attr.put("value_format", "json");
		boolean exists = XmlUtils.containsTagWithAttributes(doc, "component", attr);
		TLM.accessTLM().addReport("[TP_B_0011] Validate version comment in exported XML",1, "EQ", exists ? 1 : 0, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0076", 1);
		 try {
		        RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_G_0076", null);
		        String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
				SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);				
	        }catch(Exception e) {
	        	e.printStackTrace();
	        }
	}
}

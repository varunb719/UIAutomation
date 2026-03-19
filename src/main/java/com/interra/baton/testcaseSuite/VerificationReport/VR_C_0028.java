package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.w3c.dom.Document;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.XmlUtils;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0028 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that after analysis of files having DolbyE Audio,XML report shows : - All Programs Present in the Stream. - Errors specific to each Program. - Info specific to each Program");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_0028");
			}
	public VR_C_0028 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
	    this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0028.",1);

	    // Enable Loudness checks in Testplan (kept same as earlier)
	    Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "VR_C_0028");
	    Testplan.accessTestplan().openTestplan("VR_C_0028");
	    Testplan.accessTestplan().selectTestplanSection("Audio Quality");

	    HashMap<String, ArrayList<String>> map = new HashMap<>();
	    ArrayList<String> value = new ArrayList<>();
	    value.add("Check");
	    value.add("Log");
	    map.put("Loudness(EBU)", new ArrayList<>(value));
	    map.put("Loudness(CALM)", new ArrayList<>(value));
	    map.put("Loudness(ITU)", new ArrayList<>(value));

	    Testplan.accessTestplan().selectFeturesLogAndCheck(map);
	    Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

	    // List of input streams to validate
	    String[] paths = {
	        SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/MediaSet/001.mxf",
	        SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/ZDF/Baton Error/30S_AVCI_1080i_8_24_mxf.mxf",
	        SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/France5/C0006.mxf",
	        SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/TSR/Mire169_A14DE_16b_6x1.mxf"
	    };

	    // Schedule all tasks
	    for (String path : paths) {
	        Folders.accessFolders().scheduleTask(path, "VR_C_0028", "null");
	    }
	    
	    MonitorTask.accessMonitorTask().waitForTaskFinished();

	    // Validate XML output for each file
	    for (String path : paths) {
	        try {
	            RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(path, "xml");
	            String fileName = new File(path).getName() + ".xml";
	            String folderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";

	            Document doc = XmlUtils.loadXml(folderName + File.separator + fileName);

	            boolean validPlacement = XmlUtils.validateTagUnderSpecificStreamnode(
	                    doc, "DolbyE Audio", "DolbyEaudiochecks");

	            boolean uniquePrograms = XmlUtils.validateProgramsHaveDifferentErrors(
	                    doc, "DolbyE Audio");

	            boolean exists = validPlacement && uniquePrograms;

	            System.out.println("validPlacement = " + validPlacement);
	            System.out.println("uniquePrograms = " + uniquePrograms);

	            // TC failed as one file has issue..-- Ankit discussion pending-Garima
	            TLM.accessTLM().addReport("[VR_C_0028] Validate DolbyE XML Report Structure for " + fileName,
	                    1, "EQ", exists ? 1 : 0, 1);
	            
	        } catch (Exception e) {
	            TLM.accessTLM().addReport("[VR_C_0028] Exception validating DolbyE XML for "
	                    + new File(path).getName() + " : " + e.getMessage(), 1, "EX", 0, 1);
	        }
	    }
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0028.", 1);
		 try {
		        RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Copied TestPlan", null);
		        RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		        }catch(Exception e) {
	        	e.printStackTrace();
	        }

	  }
}
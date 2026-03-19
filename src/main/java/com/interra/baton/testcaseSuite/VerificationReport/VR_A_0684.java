package com.interra.baton.testcaseSuite.VerificationReport;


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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_0684 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton shows cineon video formats at VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0684");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0684 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0684.",1);
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
		 +File.separator + "BatonQA"  +File.separator + "StreamsforPriorityRegression" +File.separator +"6.4"   +File.separator + 
		 "Cineon"  +File.separator +"Digital_LAD_2048x1556.cin");
		 /*******************************************************************/
		 Object taskID = null;
		 try {
			 taskID = AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 e2.printStackTrace();
				 }
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Digital_LAD_2048x1556.cin");
		 TreeMap<String,String> Summarydetails =  VerificationReport.accessVerificationReport().getVRSumarryData("Digital_LAD_2048x1556.cin");
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Summary Data : " + Summarydetails ,1);
		 if(Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"Format\"").replace("\"","")).equals("Cineon Video")){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",1, 1);
			 }
		 else{
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",0, 1);
			 }
		 /***************************************************************************************/
		 ArrayList<String> nodelist = new ArrayList<String>();
		 WebElement wb = ElementParser.accessParser().processElementAsForm("VR_HIERARCHYTREE").getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			 System.out.println(elem.getText());
			 if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTreeLabel")){
				 nodelist.add(elem.getText().trim());
				 }
			 }
		 TLM.accessTLM().addReport("[REPORT | Testcase] : Node List 1 : " + nodelist,1);
//		 if(nodelist.toString().equals("[Content, Video, Cineon Video]")){  // This is older on result.
			 if(nodelist.toString().equals("[Content, Container, Elementary File, Video, Cineon Video]")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Cineon Format should be detected properly in hierirachy.",1,"EQ",1, 1);
			}else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Cineon Format should be detected properly in hierirachy.",1,"EQ",0, 1);
			}
		 /***************************************************************************************/
		 Browser.getBrowserInstance().delay(2);
		 HashMap<String,String> data1 = new HashMap<String,String>();
		 data1.put("synopsis", "Stream is analyzed with PSE Video Flash");
		 data1.put("nodename", "Cineon Video");
		 /****************************************************************************************/
		 HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport().getSpecificErrorDetails(data1);
		 /** Validate the data. **/
		 System.out.println(map1);
		 TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1,1);
		 if(map1.containsKey("OtherDetails") && map1.containsKey("Details") && map1.containsKey(SuiteUtility.accessSuiteUtility().getValue("SMPTE Timecode"))
				 && map1.containsKey(SuiteUtility.accessSuiteUtility().getValue("Frame Index")) && map1.containsKey("hh:mm:ss:msec")){
			 TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",1, 1);
			 }else{
				 TLM.accessTLM().addReport("[REPORT | Testcase] : Verify the Structure of the newly Added Error Details Window.",1,"EQ",0, 1);
				 }
		 /****************************************************************************************/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0684.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

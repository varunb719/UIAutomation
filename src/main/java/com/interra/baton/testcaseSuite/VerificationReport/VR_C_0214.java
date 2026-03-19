package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0214 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if in the error page Show Errors dropdown list  to select "
				+ "at only info then only info should be displayed in the error page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0214,VR_C_0215,VR_C_0216,VR_C_0217,VR_C_0026");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_C_0214 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0214",	1);
		/** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()
				 + "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		HashMap<String, String[]> settings = new HashMap<String, String[]>();
		String[] strarray = new String[]{"Only Info(s)"}; 
		settings.put("Show", strarray );
		VerificationReport.accessVerificationReport().applyErrorFilter(settings);
		int flag = 0;
		try{
			ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement op = elementparserop.getElementObj();
			
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", op)){
				System.out.println(elem.getText());
				if(elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\"Stream is analyzed with PSE Video Flash\"").replace("\"", ""))){
					flag = 1;
					}
				if(elem.getText().contains("Frame Layout of video track does not match the specified criteria.")){
					flag = 0 ;
					break;
					}
				}
			} catch(Exception e){
				}
		TLM.accessTLM().addReport("[REPORT | Testcase] : error page Show Errors dropdown list  to select "
				+ "at only info then only info should be displayed in the error page.",1,"EQ",flag,1);
		/****************************************************************************************************/
		HashMap<String, String[]> setting = new HashMap<String, String[]>();
		String[] array = new String[]{"All"}; 
		setting.put("Show", array );
		VerificationReport.accessVerificationReport().applyErrorFilter(setting);
		int flag2 = 0;
		try{
			ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
			WebElement op = elementparserop.getElementObj();
			
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", op)){
				System.out.println(elem.getText());
				if(elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("\"Stream is analyzed with PSE Video Flash\"").replace("\"", ""))){
					flag2 = 1;
					}
				if(elem.getText().contains("Frame Layout of video track does not match the specified criteria.")){
					flag2 = 0 ;
					break;
					}
				}
			} catch(Exception e){
				}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Error, Warning and  Info should be displayed in the error page.",1,"EQ",flag2,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0214.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

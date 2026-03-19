package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

public class VR_A_0160 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that If we select Flashiness check= disable in Report Template then View Flashiness report will not be present in Report/Actions Tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0160");
		attributeMap.put("SVN_REVISION","73502");	
	}
	public VR_A_0160(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0160.", 1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("QuickTime MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP4Streams/AM_trailer_low.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**3.After stream is scheduled successfully,open its Verification Report.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("AM_trailer_low.mp4");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(1);
		WebUtility.accessWebUtility().refreshBrowser();
		int flash_option = 1;
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
				if(elem.getAttribute("title").equals("Other Actions")){
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					List<WebElement> pt = ElementParser.accessParser().getListOfParentElements(elem);
					for(int i = 0; i < pt.size(); i++)
					{
						if(pt.get(i).getAttribute("style").equals("display: inline-block; padding-left: 5px; padding-right: 5px; margin-top: 5px; background-repeat: no-repeat;"))
						{
							List<WebElement> list_child = ElementParser.accessParser().getListOfChildElements(pt.get(i));
							for(int j  = 0; j < list_child.size(); j++)
							{
								if(list_child.get(j).getText().trim().contains("PSE Video Flash Report"))
								{
									flash_option =0;
									this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on PSE Video Flash Report option",1, "EQ", 
											WebUtility.accessWebUtility().clickElement(list_child.get(j)),1);
									break outerloop;
								}
							}
						}
					}
				}
			}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report option is not present under dropdown",1, "EQ", 
				flash_option,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0160 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}


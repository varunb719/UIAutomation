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

public class VR_A_0158 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that inside the Reports/Actions tab in VR view Flashiness check when we enable check for flashiness.>");
		attributeMap.put("JIRA_ID", "BTN-29609");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_A_0158,VR_E_0019,VR_E_0021");
		attributeMap.put("SVN_REVISION","73502");	
	}
	public VR_A_0158(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0158.", 1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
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
		VerificationReport.accessVerificationReport().configureReportDisplay("Baton Default Report");
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().refreshBrowser();
		int flash_option = 1;
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
				if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Other Actions"))){
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					List<WebElement> pt = ElementParser.accessParser().getListOfParentElements(elem);
					for(int i = 0; i < pt.size(); i++)
					{
						if(pt.get(i).getAttribute("style").equals("display: inline-block; padding-left: 5px; padding-right: 5px; margin-top: 5px; background-repeat: no-repeat;"))
						{
							List<WebElement> list_child = ElementParser.accessParser().getListOfChildElements(pt.get(i));
							for(int j  = 0; j < list_child.size(); j++)
							{
								if(list_child.get(j).getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("Video Flash Report")))
								{
									flash_option = 0;
									break outerloop;
								}
							}
						}
					}
				}
			}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report option "
				+ "is not present under dropdown",1, "EQ", flash_option,1);
		
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		WebUtility.accessWebUtility().refreshBrowser();
		flash_option = 0;
		
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		outerloop:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb1)){
				if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Other Actions"))){
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					List<WebElement> pt = ElementParser.accessParser().getListOfParentElements(elem);
					for(int i = 0; i < pt.size(); i++)
					{
						if(pt.get(i).getAttribute("style").equals("display: inline-block; padding-left: 5px; padding-right: 5px; margin-top: 5px; background-repeat: no-repeat;"))
						{
							List<WebElement> list_child = ElementParser.accessParser().getListOfChildElements(pt.get(i));
							for(int j  = 0; j < list_child.size(); j++)
							{
								if(list_child.get(j).getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("PSE Video Flash Report")))
								{
									flash_option = 1;
									this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on PSE Video Flash Report option",1, "EQ", 
											WebUtility.accessWebUtility().clickElement(list_child.get(j)),1);
									break outerloop;
								}
							}
						}
					}
				}
			}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report option is present under dropdown",1, "EQ", 
				flash_option,1);
		WebElement pse_popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : PSE Video Flash Report Pop Up has appeared successfully",1, "EQ", 
				(pse_popup != null) ? 1:0 ,1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0158 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}


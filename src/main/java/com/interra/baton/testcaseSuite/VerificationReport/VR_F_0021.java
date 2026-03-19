package com.interra.baton.testcaseSuite.VerificationReport;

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
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0021 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able add comments for Only Errors or Only Warnings");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0021,VR_F_0011,VR_F_0012");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public VR_F_0021 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0021",	1);
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		Browser.getBrowserInstance().delay(10);				
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
		
		/**  Select Detailed report from Configure Report dropdown. **/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");		
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");	
		
		/**  Select Only Error(s) option from filer dropdown. **/
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Selected Error(s) option from Severity dropdown ....... ",1,"EQ", 
				this.select_severity("error"),1);
		
		/**  Click on Add comment at Node level. **/
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Entered comment for error at Node level ....... ",1,"EQ", 
				this.enter_node_level_comment("MPEG4 Video (ID=1)", "VR_F_0021_Node_Comment"),1);
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int node_comment_flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		for(WebElement error_elem : ElementParser.accessParser().getListOfElements("td", form))
		{
			if(error_elem.getAttribute("class") != null && 
					error_elem.getAttribute("class").contains("dgrid-cell dgrid-column-description field-description"))
			{
				if(error_elem.getText().contains("Comments:"))
				{
					node_comment_flag++;
				}
				if(error_elem.getText().contains("# VR_F_0021_Node_Comment"))
				{
					node_comment_flag++;
				}
			}
		}
		
		/** TC Verification 1. */
		System.out.println(node_comment_flag);
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Comment is appearing on all errors......",1,"EQ",
				node_comment_flag, 4);
		
		/**  ************************************************************************************************************************************** **/
		
		/**  Select Only Warning(s) option from filer dropdown. **/
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Selected Warning(s) option from Severity dropdown ....... ",1,"EQ", 
				this.select_severity("warning"),1);
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Entered comment for warning at Node level ....... ",1,"EQ", 
				this.enter_node_level_comment("MPEG4 Video (ID=1)", "VR_F_0021_Node_Warning_Comment"),1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**  Switch to Errors Tab. **/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		int node_warning_comment_flag = 0;
		form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
		for(WebElement error_elem : ElementParser.accessParser().getListOfElements("td", form))
		{
			if(error_elem.getAttribute("class") != null && 
					error_elem.getAttribute("class").contains("dgrid-cell dgrid-column-description field-description"))
			{
				System.out.println("some = "+error_elem.getText());
				if(error_elem.getText().contains("Comments:"))
				{
					node_warning_comment_flag++;
				}
				if(error_elem.getText().contains("# VR_F_0021_Node_Warning_Comment"))
				{
					node_warning_comment_flag++;
				}
			}
		}
		
		/** TC Verification 2. */
		System.out.println(node_warning_comment_flag);
		TLM.accessTLM().addReport(" [ REPORT | VR ] : Comment is appearing on all warning.",1,"EQ",node_warning_comment_flag, 4);
		
		
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0021",1); 
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
     }
	  
	  private int select_severity(String severity)
		{
			int severity_flag = 0;
			WebElement wb = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE").getElementObj();
			outer:
			for (WebElement elem : ElementParser.accessParser().getListOfElements("select",wb)){
				System.out.println(elem.getAttribute("class"));
				if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("errorSeverityFilter"))
				{
					
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Selected Only Error option from the dropdown.",1,"EQ", 
							WebUtility.accessWebUtility().selectOption(elem, severity),1);
					severity_flag = 1;
					break outer;
				}
			}
			
			return severity_flag;
		}
		
		private int enter_node_level_comment(String nodename, String comment)
		{
			int node_comment_flag = 0;
			
			WebElement form = ElementParser.accessParser().processElementAsForm("VRREPORTSUMMARY").getElementObj();
			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
				if (null != elem.getAttribute("trackname") && elem.getAttribute("trackname").equals(nodename)) {
					System.out.println(elem.getAttribute("trackname"));
					for (WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)) {
						if (null != elm.getAttribute("class")
								&& elm.getAttribute("class").contains("trackErrorActionIcon")) {
							elm.click();
//							elm.click();
							TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the track icon", 1);
							break outer;
						}
					}
				}
			}
			for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
					ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
				if (elm.getText().contains("Add comment")) {
					elm.click();
					TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on Add Comment option", 1);
					break;
				}
			}
			
			WebElement popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
			
			/** Switch to iFrame to enter comment. */
			for (WebElement ele : ElementParser.accessParser().getListOfElements("iframe",popwb)){
				try{
					if(ele.getAttribute("class").equals("dijitEditorIFrame")){
						this.objBrowser.getDriverInstance().switchTo().frame(ele);
					}
				}catch(Exception e){}
			}
			WebElement wb = ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj();
			for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
				if(ELEM.getAttribute("contenteditable").equals("true")){
					TLM.accessTLM().addReport(" [ REPORT | VR ] : Node level comment has been entered into the textbox ....... ",1,"EQ", 
							WebUtility.accessWebUtility().setElementText(ELEM, comment),1);
					break;
				}
			}
			/** Switch back to Top Window. */
			this.objBrowser.getDriverInstance().switchTo().defaultContent();
			popwb = SuiteUtility.accessSuiteUtility().getBatonPopup();
			/** Click on Submit button. */
			outer:
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", popwb)){
				if(Elem.getText().equals("Submit")){
					TLM.accessTLM().addReport(" [ REPORT | VR ] : Clicked on Submit Button sucessfully",1,"EQ",
							WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
					node_comment_flag = 1;
					break outer;
				}
			}
			
			return node_comment_flag;
		}
}


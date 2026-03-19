package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0235 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that on On Left key press, previous error(s) from the current Track to be displayed,on right key press next error is displayed>");
		attributeMap.put("JIRA_ID", "BTN-28762");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0235,VR_C_0236,VR_C_0229");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public VR_C_0235 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0235",	1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		// Access the verification report    
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf" );
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		//Click expand all
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")&& wb.isDisplayed()){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR.",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
			}
		}
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb = elementparser.getElementObj();
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("The chroma format of the video does not match the specified criteria."));
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video does not match the specified criteria.\""));
		
		for(WebElement elem: ElementParser.accessParser().getListOfElements("td", wb))
		{
			System.out.println(elem.getText());
			if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video does not match the specified criteria.\"")))       //open an error in a node
			{
				elem.click();
				break;
			}
		}
		// Get baton popup to check left icon
//		ElementParser details = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
//		wb=details.getElementObj();
		Browser.getBrowserInstance().delay(2);
		wb = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(Elem.getAttribute("class") !=null && Elem.getAttribute("class").contains("errPrevIcon") )     //Move to previous error using keyboard left key
			{
				Elem.click();
				// Elem.sendKeys(Keys.ARROW_LEFT);	
				System.out.println("Success");
				break;
			}
		}
		int flag=0;
		/*  Validate the text---*/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())) {
			if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"Picture Data was found to be incomplete.\"")) || elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"Data for 4802 macroblocks out of the total 8160 macroblocks was not present for the picture.\""))) 
			{
				flag++;
			}
		}
		System.out.println(flag);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Left key works fine ",1,"EQ",flag, 2);
		// Press right arrow key
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("div", wb))
		{
			if(Elem.getAttribute("class") !=null && Elem.getAttribute("class").contains("errNextIcon") )
			{
				Elem.click();
				//	Elem.sendKeys(Keys.ARROW_RIGHT);	
				System.out.println("Success on right key ");
				break;
			}
		}
		/******** Validate right key press displays next error*****/
		Browser.getBrowserInstance().delay(3);
		WebElement wb7 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();         // Get the root path to start
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",wb7)) {
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("The chroma format of the video is 4:2:2. Specified criteria: Report as Serious if 'Chroma Format' is not 4:2:0."));
			System.out.println(elem.getText());
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("The chroma format of the video does not match the specified criteria."));
			if(elem.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video is 4:2:2. Specified criteria: Report as Serious if 'Chroma Format' is not 4:2:0.\"")))
				flag++;
			if(elem.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("\"The chroma format of the video does not match the specified criteria.\""))) 
				flag++;
			if(flag==2)
			{
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Right key press displays next error ",1,"EQ",flag, 2);
		// TODO :  Escape Button not working for firefox 46 through selenium. 
//		ElementParser esc = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
//		if(esc == null )
//		{
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ESCAPE key work properly.",1,"EQ",1,1);
//		}else{
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ESCAPE key work properly.",1,"EQ",0,1);
//		}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0235.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

	}
}
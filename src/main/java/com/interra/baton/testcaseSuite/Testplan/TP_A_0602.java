package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0602 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton would show all values of restriction properly if complex restriction is set for any check.");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0602");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0602(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_0602", 1);
		
		Navigator.navigateTo("PLANNER");	    
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "¥«¹«§");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");		
		ElementeryFormats.put("Containers", Arraylist1);		
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		
		Testplan.accessTestplan().openTestplan("¥«¹«§");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("DIDSDID");
		TestplanNew.accessTestplanNew().setLogForFeature("DIDSDID");
		
		WebElement SC7 = TestplanNew.accessTestplanNew().getRestrictionElementByName("DIDr", 0);
		WebUtility.accessWebUtility().setElementText(SC7, "978");	
		
		WebElement SC8 = TestplanNew.accessTestplanNew().getRestrictionElementByName("SDIDr", 0);
		WebUtility.accessWebUtility().setElementText(SC8, "879");
		TestplanNew.accessTestplanNew().clickOnPlusIcon(2);
		
		WebElement elem= ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement ele: ElementParser.accessParser().getListOfElements("span", elem))
		{
			if(ele.getAttribute("class") != null && ele.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")
					&& ele.getAttribute("data-dojo-attach-point") != null && ele.getAttribute("data-dojo-attach-point").equals("iconNode"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ", 
						WebUtility.accessWebUtility().clickElement(ele) ==1 ? 1:0,1);
				break;
			}
		}
		
		SC7 = TestplanNew.accessTestplanNew().getRestrictionElementByName("DIDr", 1);
		WebUtility.accessWebUtility().setElementText(SC7, "1000");	
		
		SC8 = TestplanNew.accessTestplanNew().getRestrictionElementByName("SDIDr", 1);
		WebUtility.accessWebUtility().setElementText(SC8, "1234");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		TLM.accessTLM().addReport("Opening flat view for the test plan", 1, "EQ",1, 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW")));
		/* Click on expand All */
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL"));
		String bodycontents  = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();
		System.out.println(bodycontents);
		
		List<WebElement> didElements = Browser.getBrowserInstance()
			    .getDriverInstance()
			    .findElements(By.xpath(
			        "//span[@id='ContainerEncoding.Common.DIDSDID']/ancestor::tr/following-sibling::tr  //strong[normalize-space()='is not in']/ancestor::td//table/tbody/tr[position()>1]/td[1]/span"
			    ));

		List<String> didValues = new ArrayList<>();
		for (WebElement e : didElements) {
		    didValues.add(e.getText().trim());
		}
			
		List<WebElement> sdidElements = Browser.getBrowserInstance()
		    .getDriverInstance()
		    .findElements(By.xpath("//span[@id='ContainerEncoding.Common.DIDSDID']/ancestor::tr/following-sibling::tr  //strong[normalize-space()='is not in']/ancestor::td//table/tbody/tr[position()>1]/td[2]/span"));

		List<String> sdidValues = new ArrayList<>();
		for (WebElement e : sdidElements) {
		    sdidValues.add(e.getText().trim());
		}
		boolean didCheck = didValues.contains("978") && didValues.contains("1000") && didValues.size() == 2;
		boolean sdidCheck = sdidValues.contains("879") && sdidValues.contains("1234") && sdidValues.size() == 2;


		int flag = 0;
		if(bodycontents.contains("Log DID SDID") && bodycontents.contains("DID SDID") && bodycontents.contains("Report as Serious if:")
				&& bodycontents.contains("DID SDID is not Present") && bodycontents.contains("DID SDID value is not in")
				&&  didCheck
		        && sdidCheck){
			flag=1;		
		}
		TLM.accessTLM().addReport("DID SDID found in FLAT VIEW.", 1, "EQ", 1, flag);
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  
	     		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("¥«¹«§",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "¥«¹«§.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		boolean pdfDidCheck =
		        (pdfdata.split("978", -1).length - 1) == 1 &&
		        (pdfdata.split("1000", -1).length - 1) == 1;

		boolean pdfSdidCheck =
		        (pdfdata.split("879", -1).length - 1) == 1 &&
		        (pdfdata.split("1234", -1).length - 1) == 1;
		
		boolean pdfTextCheck =
		        pdfdata.contains("Log: DID SDID") &&
		        pdfdata.contains("DID SDID") &&
		        pdfdata.contains("Report as Serious if:") &&
		        pdfdata.contains("DID SDID is not Present") &&
		        pdfdata.contains("DID SDID value is not in");
		System.out.println(pdfDidCheck);
		System.out.println(pdfSdidCheck);
		
		System.out.println(pdfTextCheck);
		
		boolean pdfCheck = pdfTextCheck && pdfDidCheck && pdfSdidCheck;

		TLM.accessTLM().addReport( "[TP_A_0602] Validate DID–SDID values appear exactly once in PDF",  1, "EQ", 1, pdfCheck ? 1 : 0
			);
		

}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0602.", 1);
		/** Delete testplan.  */
		try
		{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("¥«¹«§", null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DisableAllLogandCheck_Testplan", null);
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}

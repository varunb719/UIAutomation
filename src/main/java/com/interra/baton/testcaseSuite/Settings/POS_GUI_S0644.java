package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0644 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the features listed on License Status page When only BatonVM is available in license.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S644");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_S0644 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * @throws UnsupportedEncodingException 
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S644", 1);

		// To create a new license.
		String src = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\interrad All Features.lic";
    	String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\newLic.lic";

		ArrayList<String> array = new ArrayList<String>();
		array.add("BATONVM");
		try {
			
			//SuiteUtility.accessSuiteUtility().createCustomizedLicense(src, array, dest);
			SuiteUtility.accessSuiteUtility().Comment_All_License(src,dest);
			SuiteUtility.accessSuiteUtility().Uncomment_any_Feature(dest, array);
		
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		dest = dest.replace("/", "\\");

		try {
			SuiteUtility.accessSuiteUtility().uploadlicense(dest);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}Browser.getBrowserInstance().delay(10);
		//To check if the license is uploaded successfully.
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		LinkedHashMap<String, String> map1 = new LinkedHashMap<String, String>();
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();
		
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("vm", map2);
		Object BatonEdition = null;
		XmlRpcClient AdminBaton;
		String Edition = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (BatonEdition.toString().equals("Standard Edition")) {
			Edition  = "BATONSTANDARD";
		} 
		else if (BatonEdition.toString().equals("Enterprise Edition")) {
			Edition = "BATONENTERPRISE";
		}
		System.out.println("MAP GOT IS ::: " + map2);
		int flag = 0;
		if(map2.get("BatonVM").contains("true")){
 			flag++;
		} 
		
		if(map2.containsKey("BatonPartnerIntegration") == false) {
			flag++;
		}
		if(map2.containsKey("BatonPartnerDemo") == false) {
			flag++;
		}
		if(map2.containsKey("BatonEvaluation") == false) {
			flag++;
		}
		if(map2.containsKey("BatonDev") == false) {
			flag++;
		}
		TLM.accessTLM().addReport("[ Report | TestCase ] : License feature page status successfully found "
				+ "to be correct when BatonVm license is uploaded", 1, "EQ", (flag == 5) ? 1 : 0 ,1);
	
		int listedFlag = 0;
		if(map2.get(Edition).contains("false")   ){
			listedFlag++;
		}
		WebElement cores = Browser.getBrowserInstance().getDriverInstance().findElement
				(By.xpath("//td[contains(text(),'Number of Licensed Cores')]"));
		
		if( cores.isDisplayed())		
		
		{
			listedFlag++;
		}
		
		System.out.println(listedFlag);
		TLM.accessTLM().addReport("[ Report | TestCase ] : License feature page status successfully found to be correct when BatonVm license is uploaded", 1, "EQ", (listedFlag == 2) ? 1 : 0 ,1);
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_S644", 1);
		try {
			String dest = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "\\doc\\newLic.lic";
			File file = new File(dest);
			if (file.delete()) {
				System.out.println(file.getName() + " is deleted!");
			} else {
				System.out.println("Delete operation is failed.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void UploadLicense(String filepath) {
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Upload");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")
					&& Elem.getAttribute("name").equals("licFile")) {
				Elem.sendKeys(filepath);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : webelementpop.findElements(By.tagName("a"))) {
			if (elem.getText().equals("Upload")) {
				elem.click();
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
	}
}
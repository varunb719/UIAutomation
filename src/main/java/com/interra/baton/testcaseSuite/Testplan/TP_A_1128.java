package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1128 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that complex restriction checks of section is displayed properly in Test Plan Flat View");
		attributeMap.put("JIRA_ID", "BTN-37145");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1128");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1128(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * Author:Garima
	 *
	 ************************/
	public final void executeTestcase()  {
		
		 this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1128", 1);
		
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		 DescriptionValues.put("Name:", "TP_A_1128");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist1 = new ArrayList<String>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 ArrayList<String> Arraylist4 = new ArrayList<String>();
		 ArrayList<String> Arraylist5 = new ArrayList<String>();
		 Arraylist1.add("Containers");
		 Arraylist2.add("Elementary Video Formats");
		 Arraylist3.add("Elementary Audio Formats");
		 Arraylist4.add("Elementary Image Formats");
		 Arraylist5.add("Elementary Text Formats");
		 ElementeryFormats.put("Containers", Arraylist1);
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		 ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		 ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		 
		 TLM.accessTLM().addReport("Open Test Plan : TP_A_1128 " , 1);			
		 TestplanNew.accessTestplanNew().openTestplan("TP_A_1128");
			
		 TestplanNew.accessTestplanNew().openSectionTemplate("Data");
		 Browser.getBrowserInstance().delay(2);
		 TestplanNew.accessTestplanNew().selectTestplanSection("Dolby Vision Metadata");
		 Browser.getBrowserInstance().delay(2); 
		 TestplanNew.accessTestplanNew().setCheckForFeature("MDPrimaries");
		 Browser.getBrowserInstance().delay(2);
		 TestplanNew.accessTestplanNew().clickOnSaveChanges();
		 SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		 Browser.getBrowserInstance().delay(3);
		 
		 TestplanNew.accessTestplanNew().openTestplan("TP_A_1128"); 
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN");
		WebElement tab = tabparser.getElementObj();
		List<WebElement> List = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem1 : List) {
			try {
				if (elem1.getAttribute("data-dojo-attach-point") != null
						&& elem1.getAttribute("data-dojo-attach-point").equals("flatViewNode")) {
					TLM.accessTLM().addReport(" [ REPORT | TP_A_1128 ] : Clicked on See Flat View button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem1), 1);
					break;
				}
			} catch (Exception e) {
			}
		}	
		//WebUtility.accessWebUtility().refreshBrowser();
		int flag = 0;
		//WebElement elem = TestplanNew.accessTestplanNew().getFeatureComponent(String feature);
		//for(WebElement elements : ElementParser.accessParser().getListOfElements("span", elem)){
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().
				findElement(By.xpath("//span[text()='Dolby Vision Metadata' and @data-dojo-attach-point='titleNode']//following::table[1]"));
		
		
		for(WebElement elements : ElementParser.accessParser().getListOfElements("ALL", elem)){
				
		System.out.println(elements.getText());
			if(elements.getText().contains("ID is not 20")  && 
			elements.getText().contains("Name is not in 1000-nit, P3, D65, ST.2084, Full")
			&& elements.getText().contains("Primaries is not in")
			&& elements.getText().contains("Minimum Brightness is not .0001")
			&& elements.getText().contains("Peak Brightness is not 1000")
			
			&& elements.getText().contains("Encoding is not in pq")
			&& elements.getText().contains("Color Space is not in rgb")
			&& elements.getText().contains("Signal Range is not in computer")
			&& elements.getText().contains("Diagonal Size is not 42")
			&& elements.getText().contains("Bit Depth is not 16")
			&& elements.getText().contains("Chroma Format is not in 444")
			) {
				TLM.accessTLM().addReport("DV Metadata Component Found",1, "EQ",  1, 1);
				break;
			}
			TLM.accessTLM().addReport("DV Metadata Component Found",1, "EQ",  0, 1);		
		}
			
	}
	
			

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1126,TP_A_1127", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1128");
	}


}

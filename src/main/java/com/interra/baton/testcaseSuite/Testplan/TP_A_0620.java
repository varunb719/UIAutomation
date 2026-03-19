package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;;

public class TP_A_0620 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the options listed in the Frame layout check."
				+ "Verify that restrictions in frame layout are multi select.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0620,TP_A_0621");
		attributeMap.put("SVN_REVISION", "77807");
	}


	public TP_A_0620(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0620 ..... ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "TP_A_0620");

		Testplan.accessTestplan().openTestplan("TP_A_0620");
		ArrayList<String> values= new ArrayList<String>();
		values.add("FULL_FRAME (0)");
		values.add("SEPARATE_FIELDS (1)");
		values.add("SINGLE_FIELD (2)");
		values.add("MIXED_FIELDS (3)");
		values.add("SEGMENTED_FRAME (4)");
		values.add("INVALID (>4)");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Video Track Properties");
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		WebElement eleinner = null;
		//		// Check enable feature frame layout
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(tablist, "Frame Layout", "CheckBox", "ON", "Backward");
		List<WebElement> listelement= null;
		int flag = 0;
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("tr",tablist))
		{
			if(elem.getText().contains("Frame Layout"))
			{
				eleinner=elem;
				flag = 1 ;
				break;
			}
		}
		if(flag == 1)
			TLM.accessTLM().addReport("Report|Testcase]:  Feature Frame layout found", 1, "EQ", flag, 1);
		else{
			TLM.accessTLM().addReport("Report|Testcase]:  Feature Frame layout found", 1, "EQ", flag, 1);
			return;
		}
		
		/**TP_A_0621**/
		for(WebElement ele: ElementParser.accessParser().getListOfElements("select", eleinner))
		{
			if(ele.getAttribute("name") != null && ele.getAttribute("name").equals("Frame Layout"))
			{
				Select select=new Select(ele);
				listelement=select.getOptions();
				try
				{
					TLM.accessTLM().addReport("Report|Testcase]: Count of options in frame layout checked:", 1,"EQ",listelement.size(),6);
					// Select multiple options and validate they are saved
					Boolean result=select.isMultiple();
					try
					{
						select.selectByVisibleText("SINGLE_FIELD (2)");
						select.selectByVisibleText("SEPARATE_FIELDS (1)");
					}
					catch(Exception e) {
						TLM.accessTLM().addReport("Report| Testcase]:"+e.toString() , 1);

					}
					TLM.accessTLM().addReport("Report|Testcase]: Rwstrictions in frame layout are multi select:", 1, "EQ", result==true ? 1:0,1);
				}
				catch(Exception exc) {
					TLM.accessTLM().addReport("Report|Testcase]:"+exc.toString() ,1);
				}

				break;
			}
		}
		// Validate all values are present
		for(WebElement element: listelement)
		{
			try
			{
				if(values.contains(element.getText().trim()))
				{
					TLM.accessTLM().addReport("Report|Testcase]: Values found:"+element.getText(),1);
					values.remove(element.getText());
				}
			}
			catch(Exception exe) {
				TLM.accessTLM().addReport("Report|Testcase]:"+exe.toString() ,1);
			}
		}


		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		TLM.accessTLM().addReport("Report|Testcase]:  AllValues present in frame layout check ",1,"EQ",values.size(),0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_620", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0620");
	}
}	


package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0035 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of the page Create test plan from Built in test plan .>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID","TP_G_0035,TP_G_0036,TP_G_0037,TP_G_0038,TP_G_0039,TP_G_0040,TP_G_0041,TP_G_0043");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_G_0035(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0035", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().gotoTestplanPage();
		// Click on create button
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Create. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		// Click on Built In Test Plan
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement el : ElementParser.accessParser().getListOfElements("ALL", webelementpop)) {
			if (null != el.getAttribute("data-dojo-attach-point")
					&& el.getAttribute("data-dojo-attach-point").equals("builtInButton")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on built in testplan creation ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);

		// Validate list of built in testplans is displayed
		int flag = 0;
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setRowPerPageOnAnyPopUp("50");
		WebElement ele = ElementParser.accessParser().processElementAsForm("TESTPLAN_TEMPLATE_LISTING").getElementObj();
		ArrayList<String> tp = new ArrayList<String>();
		ArrayList<String> testplan = new ArrayList<String>();
		testplan.add("ARD_ZDF_HDF 1a and 1b-v1.1");
		testplan.add("ARD_ZDF_HDF 2a and 2b-v1.1");
		testplan.add("ARD_ZDF_HDF 3a and 3b-v1.1");
		testplan.add("AS 10 Shim HIGH_HD_2014 (25fps)");
		testplan.add("AS-11 UK DPP HD v1.1");
		testplan.add("AS-11 UK DPP SD");
		testplan.add("AVC-I 100 in MOV -  1080i50");
		testplan.add("AVC-I 100 in MOV -  1080i60");
		testplan.add("AVC-I 100 in MOV -  1080p25");
		testplan.add("AVC-I 100 in MOV -  1080p30");
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("td", ele)) {
			if (elem1.getAttribute("class") != null && elem1.getAttribute("class").contains("field-name")) {
				tp.add(elem1.getText().trim());
			}
		}
		boolean res = tp.containsAll(testplan);
		TLM.accessTLM().addReport("Report|Testcase]: List of built in  testplans is displayed", 1, "EQ",
				res == true ? 1 : 0, 1);
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "ARD_ZDF_HDF 1a and 1b-v1.1",
				"RadioButton", "ON", "Forward");
		for (WebElement elemnext : ElementParser.accessParser().getListOfElements("input", webelementpop)) {

			if (elemnext.getAttribute("value") != null && elemnext.getAttribute("value").equals("Back")
					&& elemnext.getAttribute("type") != null && elemnext.getAttribute("type").equals("button")) {
				TLM.accessTLM().addReport("Report|Testcase]: Back button is present on page", 1, "EQ", 1, 1);

			} else if (null != elemnext.getAttribute("value") && elemnext.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Testcase]: Next button takes user to workflow stage page", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemnext) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Validate back button takes back to Testplan stage page
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem2.getAttribute("value") && elem2.getAttribute("value").equals("Back")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on back button successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleval : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (eleval.getAttribute("data-dojo-attach-point") != null
					&& eleval.getAttribute("data-dojo-attach-point").equals("tplisting")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Back button took to Built in Testplan page successfully", 1, "EQ",
				flag, 1);

		for (WebElement elemnext : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elemnext.getAttribute("value") && elemnext.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clcikied on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemnext) ==1 ? 1 : 0, 1);
				break;
			}
		}
		/** TP_G_0036 starts **/
		// Select workflow stage and level
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		wb = ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj();
		flag = 0;
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("option", wb)) {
			if (elem1.getText() != null && elem1.getText().trim().equals("1 (Only Headers)")
					|| elem1.getText().trim().equals("2 (Full Parsing)")
					|| elem1.getText().trim().equals("3 (Full Decoding)")) {
				flag++;
			}
			if (flag == 3)
				break;
		}
		TLM.accessTLM().addReport("Report|testcase]: Values for workflow stage found", 1, "EQ", flag, 3);

		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Test Plan Level:", "Combo",
				"3 (Full Decoding)", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Select Workflow Stage", "Combo",
				"Analog Tape Ingest", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Select Video Quality Level", "Combo",
				"Medium Quality", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Select Audio Quality Level", "Combo",
				"Medium Quality", "Forward");
		// Click next to goto select container page
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != eleminner.getAttribute("value") && eleminner.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clcikied on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1 : 0, 1);
				break;
			}
		}
		// Validate back button takes back to workflow stage page
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem2.getAttribute("value") && elem2.getAttribute("value").equals("Back")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on back button successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleval : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (eleval.getText().contains("Select Workflow Stage")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Back button took to Workflow page successfully", 1, "EQ", flag, 1);

		for (WebElement elemnext : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elemnext.getAttribute("value") && elemnext.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Testcase] : Next button takes user to container page", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemnext) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/** TP_G_0037 starts **/
		// Select Containers and elementary formats
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag = 0;
		inner: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("titlePaneDiv")) {
				for (WebElement eleminner2 : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (eleminner2.getAttribute("role").equals("checkbox") && eleminner2.isSelected() == false) {
						flag = 1;
						break inner;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[Report|Testcase]: Containers are displayed", 1, "EQ", flag, 1);
		// Check that value is selected
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("td", webelementpop)) {
			if (flag == 0 && eleminner.getAttribute("name") != null
					&& eleminner.getAttribute("name").equals("AES3Audio")) {
				if (eleminner.findElement(By.tagName("input")).isDisplayed() && eleminner.findElement(By.tagName("input")).isSelected()) {
					flag++;
				}
			}

				if (flag == 1 && eleminner.getAttribute("name") != null
						&& eleminner.getAttribute("name").equals("MPEG2Video")) {
					if (eleminner.findElement(By.tagName("input")).isDisplayed() && eleminner.findElement(By.tagName("input")).isSelected()) {
						flag++;
						break;
					}

				}
		}
		// Select new value
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "H.264 Video", "CheckBox", "ON",
				"Forward");

		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != eleminner.getAttribute("value") && eleminner.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clicked on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		// Validate back button takes back to Select container page
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem2.getAttribute("value") && elem2.getAttribute("value").equals("Back")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on back button successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleval : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (eleval.getText().contains("Containers")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Back button took to containers page successfully", 1, "EQ", flag, 1);

		for (WebElement elemnext : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elemnext.getAttribute("value") && elemnext.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clicked on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemnext) ==1 ? 1 : 0, 1);	
				break;
			}
		}
		/** Testcase TP_G_38,39 **/   //  Add validation point for failure. 
		flag = 0;
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("tr", wb)) {
			if (elem1.getText() != null && elem1.getText().trim().equals("Name:")) {
				for (WebElement inpelem : ElementParser.accessParser().getListOfElements("input", elem1)) {
					if (inpelem.getAttribute("data-dojo-attach-point").equals("tpName")
							&& inpelem.getAttribute("data-dojo-attach-point") != null && inpelem.isDisplayed()) {
						flag++;
						TLM.accessTLM().addReport("Report|Testcase]: Name textbox found", 1,"EQ",1,1);
						break;
					}
				}
			} 
			else if (elem1.getText() != null && elem1.getText().trim().equals("Summary:")) {
				for (WebElement inpelem : ElementParser.accessParser().getListOfElements("textarea", elem1)) {
					if (inpelem.getAttribute("data-dojo-attach-point").equals("tpSummary")
							&& inpelem.getAttribute("data-dojo-attach-point") != null && inpelem.isDisplayed()) {
						flag++;
						TLM.accessTLM().addReport("Report| Testcase]: Summary textbox found", 1, "EQ", 1, 1);
	                 		break;
					}
				}
			}
			else if (elem1.getText() != null && elem1.getText().trim().equals("Description:")) {
				for (WebElement inpelem : ElementParser.accessParser().getListOfElements("div", elem1)) {
					if (inpelem.getAttribute("data-dojo-attach-point") != null
							&& inpelem.getAttribute("data-dojo-attach-point").equals("tpDescription")) {
						flag++;
						TLM.accessTLM().addReport("Report|Testcase]: Description textbox found", 1,"EQ",1,1);
					}
				}
			}
			if (flag == 3) {
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: All textbox found", 1,"EQ",flag,3);   //  Add validation point

		// Set values for all fields
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit", "MYTestplan", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Summary:", "Textarea", "Check_Testplan",
				"Forward");
		for (WebElement elemdesc : ElementParser.accessParser().getListOfElements("iframe", webelementpop)) {
			try {
				if (elemdesc.getAttribute("class").equals("dijitEditorIFrame")) {
					this.objBrowser.getDriverInstance().switchTo().frame(elemdesc);
				}
			} catch (Exception e) {
				TLM.accessTLM().addReport("Report|Testcase]: Exception " + e.toString(), 1);
			}
		}
		this.objBrowser.getDriverInstance().findElement(By.id("dijitEditorBody")).clear();
		this.objBrowser.getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys("I am Writing description");

		this.objBrowser.getDriverInstance().switchTo().defaultContent();

		/** TP_G_40,TP_G_41 starts **/
		flag = 0;
		WebElement eleinner = null;
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem2.getAttribute("value") && elem2.getAttribute("value").contains("Finish")) {
				TLM.accessTLM().addReport("Report|Testcase]:Clicked on finish button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("ALL", webelementpop)) {
			if (flag == 0 && elem2.getTagName().equals("div") && elem2.getText() != null && elem2.getText().trim()
					.equals("Test Plan has been created successfully. Do you want to edit the Test Plan now?")) {
				TLM.accessTLM().addReport("Report:POPup screen with message found", 1,"EQ",1,1);
				flag++;
			}
			if (elem2.getTagName().equals("input") && elem2.getAttribute("type") != null
					&& elem2.getAttribute("type").equals("button") && elem2.isDisplayed()
					&& elem2.getAttribute("value").equals("Yes, take me to Test Plan Editor")) {
				eleinner = elem2;
				TLM.accessTLM().addReport("Report:POPup screen with button Take me to testplan editor found", 1,"EQ",1,1);
				flag++;
			}
			if (elem2.getTagName().equals("input") && elem2.getAttribute("type") != null
					&& elem2.getAttribute("type").equals("button") && elem2.isDisplayed()
					&& elem2.getAttribute("value").equals("Stay On This Page")) {
				TLM.accessTLM().addReport("Report:POPup screen with button Stay on this page found", 1,"EQ",1,1);
				flag++;
			}
		
		if(flag==3)
			break;
		}
		TLM.accessTLM().addReport("Report|Testcase: Popup screen with two buttons found", 1, "EQ",flag,3);
		TLM.accessTLM().addReport("Report|Testcase: Clicked on Take me to testplaneditor", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
             
		Browser.getBrowserInstance().delay(10);
		// Validate the name,description,summary
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Description");
		WebElement elem_inner = ElementParser.accessParser().processElementAsForm("NORMALTABLE").getElementObj();
		int ctr = 0;
		for (WebElement elem3 : ElementParser.accessParser().getListOfElements("tr", elem_inner)) {

			if (elem3.getText().contains("Name") && elem3.getText().contains("MYTestplan")) {
				ctr++;
				TLM.accessTLM().addReport("Report| Testcase]: Name of testplan validated", 1, "EQ", 1, 1);

			} 
			else if (elem3.getText().contains("Summary") ) {
				for(WebElement list : ElementParser.accessParser().getListOfElements("input", elem3)){
					if(list.getAttribute("value")!=null && list.getAttribute("value").equals("Check_Testplan") && list.isDisplayed()){
						ctr++;
						TLM.accessTLM().addReport("Report| Testcase]: Summary of testplan validated", 1, "EQ", 1, 1);
						break;
					}
				}
			}	 
			else if (elem3.getText().contains("Details") ) {
		
				for (WebElement elemdesc : ElementParser.accessParser().getListOfElements("iframe", elem3)) {
					try {
						if (elemdesc.getAttribute("class").equals("dijitEditorIFrame")) {
							this.objBrowser.getDriverInstance().switchTo().frame(elemdesc);
							if(this.objBrowser.getDriverInstance().findElement(By.id("dijitEditorBody")).getText().equals("I am Writing description")){
								ctr++;
								TLM.accessTLM().addReport("Report| Testcase]: Description of testplan validated", 1, "EQ", 1, 1);
								break;
							}
						}
					} catch (Exception e) {
						TLM.accessTLM().addReport("Report| Testcase]: Exception : " + e.toString(), 1);
					}
				}
				
			}
			if (ctr == 3)
				break;
		}
		TLM.accessTLM().addReport("Report| Testcase]: All values have been validated ", 1, "EQ", ctr, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0035", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("MYTestplan");

	}

}

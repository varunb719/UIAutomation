package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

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

public class TP_G_0026 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the look and feel of the page Create test plan from profiled content");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID","TP_G_0026,TP_G_0027,TP_G_0028,TP_G_0029,TP_G_0030,TP_G_0031,TP_G_0032,TP_G_0034");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_G_0026(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0026", 1);
		/******** Go to testplan page. ***********/
		//Profile any file
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf";
		// To schedule another file.
		Vector parameters1 = new Vector();
		parameters1.addElement(path1);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
				return;
				}
		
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
		for (WebElement el : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (null != el.getAttribute("data-dojo-attach-point")
					&& el.getAttribute("data-dojo-attach-point").equals("profileButton")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on create button from profile test plan ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);

		// Select File Profiled in Baton
		int flag = 0;
		ElementParser Templateparser = ElementParser.accessParser().processElementAsForm("PROFILESELECTORFORM");
		WebElement Templatewb = Templateparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(Templatewb,"Profiles","CheckBox","ON","Forward");
			
		
		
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
		
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem2 : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != elem2.getAttribute("value") && elem2.getAttribute("value").equals("Back")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on back button successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem2) == 1 ? 1 : 0, 1);
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleval : ElementParser.accessParser().getListOfElements("th", webelementpop)) {
			if (eleval.getText().equals("Profiles")) {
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
		/** TP_G_0027 starts **/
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
				TLM.accessTLM().addReport("Report|Tstcase]: Clicked on next button", 1, "EQ",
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
		/** TP_G_0028 starts **/
		// Validate the checks are selected
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("td", webelementpop)) {
			if (flag == 0 && eleminner.getAttribute("name") != null
					&& eleminner.getAttribute("name").equals("LPCMAudio")) {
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
		TLM.accessTLM().addReport("[Report|Testcase]:All corresponding checks are already selected as per test plan ", 1, "EQ", flag, 2);
		
		
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != eleminner.getAttribute("value") && eleminner.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clicked on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1 : 0, 1);
				break;
			}
		}
		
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
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != eleminner.getAttribute("value") && eleminner.getAttribute("value").contains("Next")) {
				TLM.accessTLM().addReport("Report|Tstcase]: Clicked on next button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		/** Testcase TP_G_29, **/   //  Add validation point for failure. 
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
		TLM.accessTLM().addReport("Report|Testcase]: All textbox found on Test Plan Description Page", 1,"EQ",flag,3);   //  Add validation point

		// Set values for all fields
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit", "TestPlan0026", "Forward");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Summary:", "Textarea", "TestPlanSummary",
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
		this.objBrowser.getDriverInstance().findElement(By.id("dijitEditorBody")).sendKeys("Test Plan Description");

		this.objBrowser.getDriverInstance().switchTo().defaultContent();

		/** TP_G_31,TP_G_41 starts **/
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
				TLM.accessTLM().addReport("Report:POP-up screen with button Take me to testplan editor found", 1,"EQ",1,1);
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

			if (elem3.getText().contains("Name") && elem3.getText().contains("TestPlan0026")) {
				ctr++;
				TLM.accessTLM().addReport("Report| Testcase]: Name of testplan validated", 1, "EQ", 1, 1);

			} 
			else if (elem3.getText().contains("Summary") ) {
				for(WebElement list : ElementParser.accessParser().getListOfElements("input", elem3)){
					if(list.getAttribute("value")!=null && list.getAttribute("value").equals("TestPlanSummary") && list.isDisplayed()){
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
							if(this.objBrowser.getDriverInstance().findElement(By.id("dijitEditorBody")).getText().equals("Test Plan Description")){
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0026", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan0026");

	}

}

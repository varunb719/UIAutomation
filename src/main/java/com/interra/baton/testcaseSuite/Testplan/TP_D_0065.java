package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0065 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private ArrayList<String> tagname = new ArrayList<String>();

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that an admin user will be able to select multiple test plans and add and remove particular tag from all of them.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_D_0001,TP_D_0002,TP_D_0021,TP_D_0065,TP_D_0066");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0065(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0065", 1);
		/*** TP_D_1,2 ***************/
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("testtag", "for audio");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		tagname.add("testtag");
		Browser.getBrowserInstance().delay(5);
		// Validate tag is displayed on manage tag bar
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		int flag = 0;
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getText().equals("testtag") && eleinner.isDisplayed()) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report| Testcase]: Tag found: ", 1, "EQ", flag, 1);
		/** TP_D_65,TP_D_0001 **/
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Video Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");

		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Check for apply button
		flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (eleminner.getAttribute("type") != null && eleminner.getAttribute("type").equals("button")
					&& eleminner.isDisplayed() && eleminner.getAttribute("value") != null
					&& eleminner.getAttribute("value").trim().equals("Apply")) {

				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" Report|Testcase]:Apply tag is visible.", 1, "EQ", flag, 1);

		// Get the tags and their icn display status
		HashMap<String, HashMap<String, String>> data = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> icon = new HashMap<String, String>();
	    for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if (eleminner.getText().isEmpty() == false) {
				TLM.accessTLM().addReport("Report|Testcase]: Tag found:" + eleminner.getText(), 1, "EQ", 1, 1);
				flag = 0;
				for (WebElement ele : ElementParser.accessParser().getListOfElements("div", eleminner)) {

					if (ele.getAttribute("class").contains("addIcon ") && ele.isDisplayed()) {
						icon.put("plus", "Visible");
						flag++;
						TLM.accessTLM().addReport("Report | Testcase]: Add icon visible", 1, "EQ", 1, 1);
					} else if (ele.getAttribute("class").contains("removeIcon ") && ele.isDisplayed()) {
						icon.put("Minus", "Visible");
						flag++;
						TLM.accessTLM().addReport("Report | Testcase]:Remove icon visible", 1, "EQ", 1, 1);
					}
					if (flag == 2) {
						TLM.accessTLM().addReport("Report|Testcase]: Option to add,remove tags found for" + eleminner.getText(),
								1, "EQ",flag, 2);
						break;
					}
				}
				data.put(eleminner.getText(), icon);
			}
		}
		/** Validate all **/
	    System.out.println("asfsaf"+data.keySet().size());
	    System.out.println(data.keySet().toString());
		TLM.accessTLM().addReport("Report| Testcase]: All tags are present", 1, "EQ", data.keySet().size(), 10);
	 /** TP_D_0001 * ends**/
		
		
		 // Add resolution tags
		for (WebElement elemin : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (elemin.getText().trim().equals("Resolution")) {
				TLM.accessTLM().addReport("Clicking done on Resolution tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemin) == 1 ? 1 : 0, 1);
				break;
			}
		}
		flag = 0;
		WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (el.getText().trim().equals("720x480") || el.getText().trim().equals("4096x2160")) {
				WebUtility.accessWebUtility().clickElement(el);
				objBrowser.delay(1);
				WebUtility.accessWebUtility().clickElement(el);
				
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("addIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						flag++;
						break;
					}

				}
			}
			if (flag == 2) {
				break;
			}
		}
		// Click apply
		wbj = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (e3.getAttribute("value") != null && e3.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/*** Validate the tags ***/
		Browser.getBrowserInstance().delay(3);
		int flag1 = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
			if (elename.getText().trim().contains("Video Test Plan")) {
				try
				{
				for (WebElement eleid : ElementParser.accessParser().getListOfElements("span", elename)) {
					if (eleid.getAttribute("class").contains("tagimg")) {
						TLM.accessTLM().addReport("Report|Testcase]: Tag image found", 1, "EQ", 1, 1);
						Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
						actions.moveToElement(eleid).perform();
						Browser.getBrowserInstance().delay(3);
						String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
						if (tooltip.contains("4096x2160")) {
							flag1 = 1;
							break outer;

						}

					}
				}

			}
		catch(Exception e)	{
			TLM.accessTLM().addReport("Report|Testcase]:"+ e.getMessage(),1, "EQ",0,1);
		}
		} 
		}
		TLM.accessTLM().addReport("Report: Tooltip message validated", 1, "EQ", flag1, 1);
		/*********** TP_D_0066 Remove a tag */////
		flag = 0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Video Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		// Click Add/remove
		wbj = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for (WebElement eleTag : ElementParser.accessParser().getListOfElements("button", wbj)) {
			if (eleTag.getText().contains("Add/ Remove Tags")) {
				TLM.accessTLM().addReport("Clicking done on add/remove tags.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleTag) == 1 ? 1 : 0, 1);
				break;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (eleminner.getText().trim().equals("Resolution")) {
				TLM.accessTLM().addReport("Clicking done on Resolution tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Click remove icon
		ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer2: for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (el.getText().trim().equals("720x480") || el.getText().trim().equals("4096x2160")) {
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("removeIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						flag++;
						break;
					}

				}
			}
			if (flag == 2) {
				break outer2;
			}
		}
		// Click apply
		wbj = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (e3.getAttribute("value") != null && e3.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/**** Validate removal of tags */////
		Browser.getBrowserInstance().delay(3);
		int flag3 = 1;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		outer3: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {
			if (elename.getText().trim().contains("Video Test Plan")) {
				for (WebElement eleid : ElementParser.accessParser().getListOfElements("img", elename)) {
					if (eleid.getAttribute("src").contains("tags.png")) {
						flag3 = 0;
					}
				}
				TLM.accessTLM().addReport("Removal successful.", 1, "EQ", flag3, 1);
				break outer3;
			}

		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0065", 1);
		List<String> listtag=new ArrayList<String>();
		listtag.add("testtag");
		Testplan.accessTestplan().deleteTag(listtag);

	}
}

package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0010 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private ArrayList<String> usertag = new ArrayList<String>();

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user can tag any testplan and on the basis of tag if the name  of the tag is in special character and user can search the testplan.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0010,TP_D_0011,TP_D_0035,TP_D_0036,TP_D_0043,TP_D_0021");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0010(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0010", 1);

		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0010");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0011");
		HashMap<String, String> tagdetail = new HashMap<String, String>();

		// Tag details
		tagdetail.put("!@#$%^&", "@%&");
		tagdetail.put("뮻호뮻호", "뮻호뮻호");

		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Browser.getBrowserInstance().delay(5);

		// Select testplan and add/remove tags
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0010", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("뮻호뮻호", "Add");
		Testplan.accessTestplan().editTags(taglist);

		// Hover on tag and check testplan is listed
		HashMap<String,ArrayList<String>>tags=new HashMap<String,ArrayList<String>>();
		ArrayList<String> tagname = new ArrayList<String>();
		ArrayList<String> subtag = new ArrayList<String>();
		tags.put("뮻호뮻호",subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);

		// Validate only 1 testplan is listed
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().equals("")== false)
				tagname.add(eleminner.getText());
			if (eleminner.getText().equals("TP_D_0010")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}

		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);
		taglist.clear();
		tagname.clear();

		/** TP_D_11 **/
		WebUtility.accessWebUtility().refreshBrowser();
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0011", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
//		taglist.put("!@#$%^&", "Add");
//		Testplan.accessTestplan().editTags(taglist);
		WebElement plusicon1 = SuiteUtility.accessSuiteUtility().getDivElementText("!@#$%^&");
		WebUtility.accessWebUtility().clickElement(plusicon1.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		WebUtility.accessWebUtility().clickElement(plusicon1.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Apply");

		// Hover on tag and check testplan is listed
		tags.clear();
		tags.put("!@#$%^&", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		// Validate only 1 testplans are listed
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().equals("")== false)
				tagname.add(eleminner.getText());
			if (eleminner.getText().equals("TP_D_0011")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);
		tagname.clear();

		/**TP_D_43,TP_D_36 Go to SET UP PAGE **/
//		HashMap<String, String> tagdetail = new HashMap<String, String>();
//		ArrayList<String> tagname = new ArrayList<String>();
//		ArrayList<String> subtag = new ArrayList<String>();
		flag = 0;
		// Click on testplan mapping
//		String menuitem = "Setup/CheckerServers/TestPlanMapping";
//		loop: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
//				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
//			if (elem.getText().trim().equals("Checker Servers")) {
//				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
//				WebElement wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
//				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
//				for (WebElement element : elemList) {
//					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
//						TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",
//								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
//						break loop;
//					}
//				}
//			}
//		}
		Navigator.navigateTo("Test Plan Mapping");

		Browser.getBrowserInstance().delay(5);
		ArrayList<String>dtag=new ArrayList<String>();// With all default and compare
		dtag.add("Standards");
		dtag.add("Container");
		dtag.add("Format");
		dtag.add("Resolution");
		dtag.add("Scanning");
		dtag.add("Frame Rate");
		dtag.add("VFormat");
		dtag.add("Content Type");
		dtag.add("Audio Track");

		ArrayList<String>defaulttag=new ArrayList<String>();
		WebElement	elem=ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if(eleinner.isDisplayed())
				defaulttag.add(eleinner.getText());
			/** TP_D_0043**/
			if (eleinner.getText().equals("뮻호뮻호"))      {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on tag :" +eleinner.getText(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1: 0, 1);
				// Validate that testplan with unicode tag applied is displayed
				wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
				for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", wbj)) {
					tagname.add(eleminner.getText());
					if (eleminner.getText().equals("TP_D_0010")) {
						flag++;
						TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
					}
				}
				TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
			}
		}
//		defaulttag.remove(15);
		//Check all default tags are listed
		Boolean res=defaulttag.containsAll(dtag);
		TLM.accessTLM().addReport("Report|Testcase]:, All default tags are listed", 1,"EQ",res ==true ? 1:0 , 1);

		//Validate all user created tags are displayed-TP_D_36
		flag=0;
		for(WebElement element:ElementParser.accessParser().getListOfElements("img", elem))
		{
			if(element.getAttribute("src" ) != null && element.getAttribute("src" ).contains("LightRight.png"))
			{
				if(element.isDisplayed()) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on image to view more tags", 1, "EQ"
							,WebUtility.accessWebUtility().clickElement(element) ==1 ? 1:0 , 1);
					break;
				}
				
			}
		}
		elem=ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if(eleinner.isDisplayed())
				defaulttag.add(eleinner.getText());
		}
		res=defaulttag.contains("!@#$%^&");
		if(res)
		{
			TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] : Tag !@#$%^&  found from page  ..", 1);
			flag++;
		}
		res=defaulttag.contains("뮻호뮻호");
		if(res)
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tag  뮻호뮻호  found from page  ..", 1);
			flag++;
		}

		TLM.accessTLM().addReport("Report|Testcase]: User added tags are displayed on top in test plan listing" , 1, "EQ", flag, 2);

		flag=0;
		/** TP_D_21**/
		tagname.clear();
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(4);
		tags.put("!@#$%^&", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);

		// Validate only 1 testplans are listed
		Browser.getBrowserInstance().delay(4);
	    wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().equals("")== false)
				tagname.add(eleminner.getText());
			if (eleminner.getText().equals("TP_D_0011")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);
		// Validate  testplan with admin applied tag are visible 
		//		usertag.add("뮻호뮻호");
		//		usertag.add("!@#$%^&");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0010", 1);
		Home.accessHome().batonLogout(1);	
		Home.accessHome().batonLogin("admin", "admin", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0010");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0011");
		usertag.add("뮻호뮻호");
		usertag.add("!@#$%^&");
		Testplan.accessTestplan().deleteTag(usertag);
	}
}

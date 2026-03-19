package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0009 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify tags can be added/ removed by clicking on tag icon under tag column"
				+ "Verify that user can tag any testplan and on the basis of tag and user can search the testplan."
				+"Verify that Baton shows the testplan in categorization manner according to the tag while scheduling some tasks.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_D_0007, TP_D_0008, TP_D_0009,TP_D_0024,TP_D_0025");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0009(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0009", 1);
		WebElement webelementpop = null;
		int flag=0;
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("MP4 Test Plan");
		Testplan.accessTestplan().gotoTestplanPage();
		
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		
          // Apply tag 2 under audio track to the MP4 testplan
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
	    webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elemin : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (elemin.getText().trim().equals("Audio Track")) {
				TLM.accessTLM().addReport("Clicking done on Audio track tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemin) == 1 ? 1 : 0, 1);
				break;
			}
		}
		objBrowser.delay(2);
    	WebElement ele = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer:for (WebElement el : ElementParser.accessParser().getListOfElements("tr", ele)) {
			if (el.getText().trim().equals("2") ) {
				WebUtility.accessWebUtility().clickElement(el);
				flag++;
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("addIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[ Report|Testcase ]: Tag selected",1,"EQ",flag,1);
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (eleminner.getAttribute("type") != null && eleminner.getAttribute("type").equals("button")
					&& eleminner.isDisplayed() && eleminner.getAttribute("value") != null
					&& eleminner.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
//	String confirm=null;
//
//		try
//		{
//			confirm=SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
//			TLM.accessTLM().addReport("[ Report|Testcase ]:Tags applied",1, "EQ",
//					confirm.contains("Tags applied Successfully") ? 1: 0, 1);
//		}
//		catch(Exception e) {
//			TLM.accessTLM().addReport("[ Report| Testcase ] : Tags applied"+ e.getMessage(),1, "EQ",0,1);
//		}
		SuiteUtility.accessSuiteUtility().verifyToastContent("Tags applied Successfully");
		/** TP_D_0024**/
		Browser.getBrowserInstance().delay(2);
		//Schedule file for verification
		String path=SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
				+ File.separator + "Oliver_Data" + File.separator +"Data1"+File.separator+"TestStreams"+File.separator+"MP4Streams"
				+File.separator+"output.mp4";
		this.objBrowser.objTLM.addReport("This API schedule File/Folder for verification.", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                this.objBrowser.objTLM.addReport(" Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(path);
                web.sendKeys(Keys.ENTER);
                this.objBrowser.objTLM.addReport("The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		this.objBrowser.objTLM.addReport("Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		
		//Clicking on The Checbox which will select all the Sub Folders and File in the Main Folder
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox","ON","Backward");
		//Clicking on the Verification button
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		  webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		 HashMap<String,ArrayList<String>>tags =new HashMap<String,ArrayList<String>>();
		 ArrayList<String>taginner=new ArrayList<String>();
		 taginner.add("2");
		 tags.put("Audio Track", taginner);
		 Testplan.accessTestplan().selectTagsfromTagsBar(tags,1);
		 Browser.getBrowserInstance().delay(4);
		 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		 for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
				if (eleinner.getText().trim().contains("Select Test Plan"))  {
					Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
					actions.moveToElement(eleinner).perform();
					break;
				}
		 }
	 //Select the radio button for testplan
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "MP4 Test Plan", "RadioButton", "ON", "Backward");
            //Click verify button
			 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			Folders.accessFolders().clickverifybutton(webelementpop);
			MonitorTask.accessMonitorTask().waitForTaskFinished();
			
			// Validate task is finished
			WebElement elem = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
			for(WebElement elem2 : ElementParser.accessParser().getListOfElements("img", elem)) 	
			{
				if (elem2.getAttribute("src") != null && elem2.getAttribute("src").contains("status_finished.png")) 
				{
				   TLM.accessTLM().addReport("Report|Testcase]:File verification completed", 1, "EQ", 1, 1);
					break;
				}
			}
			/*********************End of TP_D_24**/
			
			/** TP_D_25**/
			WebUtility.accessWebUtility().editFormElementForLabel(elem, "output.mp4", "CheckBox" ,"ON", "Backward");
			elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
			loop:for(WebElement eleminner: ElementParser.accessParser().getListOfElements("span", elem))
			{
				if(eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Reschedule"))
				{
					TLM.accessTLM().addReport("Report|Testcase]:Clicked on dropdown icon to reschedule with",1,"EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) ==1 ? 1:0 ,1);
					try
					{
						WebElement inner=ElementParser.accessParser().processElementAsForm("RESCHEDULE_WITH").getElementObj();
						for(WebElement element: ElementParser.accessParser().getListOfElements("a", inner))
					{
						if(element.getText().equals("Reschedule With") && element.isDisplayed())
						{
							TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with",1,"EQ",
									WebUtility.accessWebUtility().clickElement(element) ==1 ? 1:0 ,1);
						break loop;
				}
					}
			}
					catch(Exception e) {
						TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with"+e.toString(),1);
					}
				}
			}
			Browser.getBrowserInstance().delay(4);
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// tags.put("Audio Track", taginner);
			 Testplan.accessTestplan().selectTagsfromTagsBar(tags,1);
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();;
			 for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
					if (eleinner.getText().trim().contains("Select Test Plan"))  {
						Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
						actions.moveToElement(eleinner).perform();
						break;
					}
			 }
			 WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "MP4 Test Plan", "RadioButton", "ON", "Backward");
             //Click OK button
			 webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			 for(WebElement e :ElementParser.accessParser().getListOfElements("input",webelementpop)){
				  if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("ok")){
					  TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on OK Button sucessfully",1,"EQ",
								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
				  }
			 }
				// Validate file is rescheduled
//					 confirm = null;
//					try {
//						confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
//						TLM.accessTLM().addReport("[ REPORT | Testcase ] : 1 file(s) were rescheduled succcesssfully " + confirm, 1, "EQ",
//								confirm.contains("were rescheduled successfully.") ? 1 : 0, 1);
//					} catch (Exception e) {
//						TLM.accessTLM().addReport("[ REPORT | Testcase ] :  1 file(s) were rescheduled succcessfully : " + e.getMessage(), 1,
//								"EQ", 0, 1);
//					}
		SuiteUtility.accessSuiteUtility().verifyToastContent("rescheduled successfully.");
			 
			 
		MonitorTask.accessMonitorTask().waitForTaskFinished();
			/**End of TP_D_25**/
			
		Testplan.accessTestplan().gotoTestplanPage();
		Browser.getBrowserInstance().delay(2);
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		// Click on audio track in  tagbar
		/** TP_D_9 validation  - Select tag applied and corresponding testplan with tag is displayed **/
		elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		try
		{
			loop:for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
				if (eleminner.getText().trim().contains("Audio Track"))  {
					Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
					actions.moveToElement(eleminner).perform();
					for(WebElement wbchild: ElementParser.accessParser().getListOfFollowingSiblingElements(eleminner))
					{
						for(WebElement elemchild:ElementParser.accessParser().getListOfElements("span", wbchild)){
							if(elemchild.getText().trim().equals("2"))
							{
								TLM.accessTLM().addReport("Report|Testcase]: Clicked on 2 ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(elemchild) == 1 ? 1:0 ,1);
								break loop;
							}
						}
					}
				}
			}
		}
		catch(Exception e2)	{
			TLM.accessTLM().addReport("Report|Testcase]:"+ e2.getMessage(),1, "EQ",0,1);
		}
		// Validate MP4 testplan is displayed
		flag=0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for(WebElement eleminner: ElementParser.accessParser().getListOfElements("a", wbj))
		{
			if(eleminner.getText().trim().equals("MP4 Test Plan") && eleminner.isDisplayed()) {
				flag=1;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Testplan with tag applied is displayed", 1, "EQ", flag, 1);
		/** TP_D0007**/
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		int flag1=0;
		String tooltip=Testplan.accessTestplan().hoveroverTag("MP4 Test Plan");
		if (tooltip.contains("2")) {
			flag1 = 1;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Tag applied visible on hovering", 1, "EQ", flag1, 1);
								
		/************ TP_D_8--  Click on tag icon and remove tag****/
				    	
		Navigator.navigateTo("PLANNER"); 	
		Browser.getBrowserInstance().delay(6);
		WebElement el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='MP4 Test Plan']//following::span[@class='tagimg'][1]"));
		Browser.getBrowserInstance().delay(3);
	//	WebUtility.accessWebUtility().clickElement(el1);
		TLM.accessTLM().addReport("Report|ALB}: Clicked on tag icon",1,"EQ",WebUtility.accessWebUtility().clickElement(el1) == 1 ? 1:0,1);

		Browser.getBrowserInstance().delay(3);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elemin : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (elemin.getText().trim().equals("Audio Track")) {
				TLM.accessTLM().addReport("Clicking done on Audio track tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemin), 1);
				break;
			}
		}
        Browser.getBrowserInstance().delay(4);
        webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
        outer2:	for (WebElement el : ElementParser.accessParser().getListOfElements("tr", webelementpop)) 
        {
			if (el.getText().trim().equals("2") ) {
				WebUtility.accessWebUtility().clickElement(el);
				for (WebElement el2 : ElementParser.accessParser().getListOfElements("div", el)) {
					if (el2.getAttribute("class").contains("removeIcon inactive")) {
						TLM.accessTLM().addReport("Clicking done on " + el.getText() + "tag", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(el2) == 1 ? 1 : 0, 1);
						flag++;
						break outer2;
					}
				}
			} 
        }
		wbj = ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj();
		for (WebElement e3 : ElementParser.accessParser().getListOfElements("input", wbj)) {
			if (e3.getAttribute("value") != null && e3.getAttribute("value").trim().equals("Apply")) {
				TLM.accessTLM().addReport("Clicking done on Apply.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e3) == 1 ? 1 : 0, 1);
				break;
			}
		}

//		confirm=null;
//
//		try
//		{
//			confirm=SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
//			TLM.accessTLM().addReport("Report|Testcase]:Tags removed",1, "EQ",
//					confirm.contains("Tags removed Successfully") ? 1: 0, 1);
//		}
//		catch(Exception e) {
//			TLM.accessTLM().addReport("Report|Testcase]:Tags removed"+ e.getMessage(),1, "EQ",0,1);
//		}
		SuiteUtility.accessSuiteUtility().verifyToastContent("Tags removed Successfully");

		//Validate tags are deleted
		flag=0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
    	outer:for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", wbj)) {

			for (WebElement eleid : ElementParser.accessParser().getListOfElements("a", elename)) {
				if (eleid.getText().trim().equals("MP4 Test Plan")) {
					JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
					exc.executeScript("arguments[0].scrollIntoView();", eleid);
					for (WebElement inner : ElementParser.accessParser().getListOfElements("img", elename)) {
						if (inner.getAttribute("src") != null && inner.getAttribute("src").contains("tags.png")) {
							flag=1;
							break outer;
						}
					}
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Tag not found", 1, "EQ", flag, 0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0009", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}	
}

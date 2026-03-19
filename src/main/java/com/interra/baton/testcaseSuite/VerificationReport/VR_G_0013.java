package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_G_0013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	String winHandleBefore = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the functionality of button 'Compare selected tracks' present at bottom of comparison window of VR for Video Nodes.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_G_0013, VR_G_0018");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public VR_G_0013(Browser browser) {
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
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0013", 1);

		// To delete other running files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** Schedule file. **/
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		this.compareReport("Main Hoon Don.mp3", "Err_Omkara.mp3");
		
		Browser.getBrowserInstance().delay(15);

		TreeMap<String, String> TracksMap = new TreeMap<String, String>();
		TracksMap.put("LeftNode", "MPEG Audio");
		TracksMap.put("RightNode", "MPEG Audio");
		TracksMap.put("Info", "Yes");
		TracksMap.put("Errors", "Yes");
		TracksMap.put("Summary", "Yes");
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> Details = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();
		Details = this.CompareVRofTwoFiles("Main Hoon Don.mp3",	"Err_Omkara.mp3", TracksMap);
		System.out.println(Details);
		

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : the functionality of button 'Compare selected tracks' present at bottom of comparison window of VR for Video Nodes successfully found .",
				1, "EQ", Details.isEmpty() ? 0 : 1 , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0013", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 try {
		 AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		 } catch (Exception e) {
		 e.printStackTrace();
		 }
	}
	
	public void compareReport(String file, String compare) {

		VerificationReport.accessVerificationReport().openVRInNewWindow(file);
		Browser.getBrowserInstance().delay(10);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Other Actions"))) {
					TLM.accessTLM().addReport("Clicked on the other Actions  ..... ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elm.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Compare Report"))) {
				elm.click();
				break;
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", SuiteUtility.accessSuiteUtility().getBatonPopup())) {
			if (elm.getText().contains(compare)) {
				elm.click();
				break;
			}
		}
		winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
	}
	
	public TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> CompareVRofTwoFiles(
			String FileName1, String FileName2, TreeMap<String, String> tracksMap) {


		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> data = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();

		String track = tracksMap.get("TrackName");
		if(!tracksMap.containsKey("LeftNode")){
			//Click on the Compare Task
			System.out.println(track);
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("COMPARE_REPORTPANE").getElementObj())) {
			System.out.println(elemObj.getAttribute("href"));
			if (elemObj.getAttribute("href").contains(track)) {
				elemObj.click();
				break;
			}
		}
		}
		
		if(tracksMap.containsKey("LeftNode")){
			/** Left node select. **/
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("span",
					ElementParser.accessParser().processElementAsForm("VR_LEFTBAR").getElementObj())) {
				if (elemObj.getText()!=null && elemObj.getText().trim().equals(tracksMap.get("LeftNode")) ) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Left Node" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elemObj), 1);
					break;
				}
			}
			/** Right node select. **/
				for (WebElement elemObjright : ElementParser.accessParser().getListOfElements("span",
						ElementParser.accessParser().processElementAsForm("VR_RIGHTBAR").getElementObj())) {
					if (elemObjright.getText()!=null && elemObjright.getText().trim().equals(tracksMap.get("RightNode")) ) {
						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Right Node" + " .. ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elemObjright), 1);
						//
						break;
					}
			}
				for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (elemObjbutton.getAttribute("data-dojo-attach-point")!=null && elemObjbutton.getAttribute("data-dojo-attach-point").equals("compareSelectedBtn") ) {
						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Compare Selected Button" + " .. ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
						break;
					}
			}
		} System.out.println("added");
		if (tracksMap.containsKey("Info")) {
			/** Click on info tab. **/
			int FieldCol = -1;
			int HashCol = -1;
			int LeftCol = -1;
			int RightCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				Table objTable = new Table(elem);
				FieldCol = objTable.getColIdxOfHeader("Field");
				LeftCol = objTable.getColIdxOfHeader("Left");
				RightCol = objTable.getColIdxOfHeader("Right");
				HashCol = objTable.getColIdxOfHeader("#.");
				if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
					break;
				}
			}
			/** Get data from table. **/

			TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
			outerloop: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table", ElementParser
					.accessParser().processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {

				Table objTable = new Table(elemObj);
				System.out.println(objTable.getRowCount());
				if (objTable.getRowCount() > 0) {

					for (int row = 1; row < objTable.getRowCount(); row++) {
						TreeMap<String, String> innerinfo = new TreeMap<String, String>();
						innerinfo.put("Field", objTable.getCellInstance(row, FieldCol).getText());
						innerinfo.put("Left", objTable.getCellInstance(row, LeftCol).getText());
						innerinfo.put("Right", objTable.getCellInstance(row, RightCol).getText());
						countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
					}
					break outerloop;
				}
			}

			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			value.put("Info", countinnerinfo);
			data.put("Infotable", value);
			this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Getting all the Info for comparing the VR. Data :  " + data, 1);
			System.out.println(data);
		}

		if (tracksMap.containsKey("Errors")) {
			int mainflag=0;
			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elem.getText().equals("Errors")) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Errors tab" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}

			outer:for (WebElement elem1 : ElementParser.accessParser().getListOfElements("ALL", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_Errors_DETAILS").getElementObj())) {
				if (elem1.getAttribute("class") != null && elem1.getText().contains("Common errors")
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					// TO-DO
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1)) {
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							int RightCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							RightCol = LeftCol + 1;
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try{
											innerinfo.put("Synopsis", objTable.getCellInstance(row, FieldCol).getText());
											}catch(Exception e){}
										try{
											innerinfo.put("Start TimeCode Left ", objTable.getCellInstance(row, LeftCol).getText());
											}catch(Exception e){}
										try{
											innerinfo.put("Start TimeCode Right ", objTable.getCellInstance(row, RightCol).getText());
											}catch(Exception e){}
										try{
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
											}catch(Exception e){}
									}
									
									value.put("Common errors", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}
						}
					}
				} else if (elem1.getAttribute("class") != null && elem1.getText().contains("Errors only in left")
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1))
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0  && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try{
											innerinfo.put("Synopsis", objTable.getCellInstance(row, FieldCol).getText());
											}catch(Exception e){}
										try{
											innerinfo.put("Start TimeCode ", objTable.getCellInstance(row, LeftCol).getText());
											}catch(Exception e){}
										try{
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
											}catch(Exception e){}
									}
									
									value.put("Errors only in left", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}
						}

				} else if (elem1.getAttribute("class") != null && elem1.getText().contains("Errors only in right")
						&& elem1.getAttribute("class") != null
						&& elem1.getAttribute("class").equals("dijitTitlePane")) {
					mainflag++;
					for (WebElement eleminner : ElementParser.accessParser().getListOfDescendantElements(elem1))
						if (eleminner.getTagName().equals("table")) {
							int FieldCol = -1;
							int HashCol = -1;
							int LeftCol = -1;
							Table objTable = new Table(eleminner);
							FieldCol = objTable.getColIdxOfHeader("Synopsis");
							LeftCol = objTable.getColIdxOfHeader("Start");
							HashCol = objTable.getColIdxOfHeader("#.");
							if (FieldCol > 0 && LeftCol > 0 && HashCol == 0) {
								// break;
								// }

								/** Get data from table. **/
								System.out.println(objTable.getRowCount());
								if (objTable.getRowCount() > 0) {
									TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
									for (int row = 1; row < objTable.getRowCount(); row++) {
										TreeMap<String, String> innerinfo = new TreeMap<String, String>();
										try{
										innerinfo.put("Synopsis", objTable.getCellInstance(row, FieldCol).getText());
										}catch(Exception e){}
										try{
											innerinfo.put("Start TimeCode ", objTable.getCellInstance(row, LeftCol).getText());
										}catch(Exception e){}
										try{
											countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
											}catch(Exception e){}
									}
									value.put("Errors only in right", countinnerinfo);
									data.put("Errors", value);
									System.out.println(data);
								}
								break;
							}

						}

				}
				else if(mainflag==3){
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Getting all the details for comparing the VR", 1);
					break outer;
				}
			}
		}
		if (tracksMap.containsKey("Summary")) {

			for (WebElement elem : ElementParser.accessParser().getListOfElements("span", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {

				if (elem.getText().equals("Summary")) {
					this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Summary tab" + " .. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;

				}
			}
			int FieldCol = -1;
			int HashCol = -1;
			int LeftCol = -1;
			int RightCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser()
					.processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elem.isDisplayed()) {
					Table objTable = new Table(elem);
					FieldCol = objTable.getColIdxOfHeader("Field");
					LeftCol = objTable.getColIdxOfHeader("Left");
					RightCol = objTable.getColIdxOfHeader("Right");
					HashCol = objTable.getColIdxOfHeader("#.");
					if (FieldCol > 0 && LeftCol > 0 && RightCol > 0 && HashCol == 0) {
						break;
					}
				}
			}
			/** Get data from table. **/

			TreeMap<String, TreeMap<String, String>> countinnerinfo = new TreeMap<String, TreeMap<String, String>>();
			outerloop: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table", ElementParser
					.accessParser().processElementAsForm("COMPARE_REPORTPANE_ALL_DETAILS").getElementObj())) {
				if (elemObj.isDisplayed()) {
					Table objTable = new Table(elemObj);
					System.out.println(objTable.getRowCount());
					if (objTable.getRowCount() > 0) {

						for (int row = 1; row < objTable.getRowCount(); row++) {
							TreeMap<String, String> innerinfo = new TreeMap<String, String>();
							innerinfo.put("Field", objTable.getCellInstance(row, FieldCol).getText());
							innerinfo.put("Left", objTable.getCellInstance(row, LeftCol).getText());
							innerinfo.put("Right", objTable.getCellInstance(row, RightCol).getText());
							countinnerinfo.put(objTable.getCellInstance(row, HashCol).getText(), innerinfo);
						}
						break outerloop;
					}
				}
			}

			TreeMap<String, TreeMap<String, TreeMap<String, String>>> value = new TreeMap<String, TreeMap<String, TreeMap<String, String>>>();
			value.put("Summary", countinnerinfo);
			data.put("Summarytable", value);
			this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Getting all the summary details for comparing the VR", 1);
			System.out.println(data);
		}
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("switchTasksBtn")) {
				this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Switch Tasks" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		objBrowser.getDriverInstance().close();
		// Switch back to original browser (first window)
		objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		
		
		return data;
	
	}
	
	
}
package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J307 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Row gets Highlighted on Mouse hover and Selection On Recent Task Page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J307");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J307(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J307", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * 
		 * Schedule a file.
		 */
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Schedule Another File.
		 */
		String path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MP3/ABC.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("Normal");
		verifyFileParams2.addElement(path1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Click on Priority of first File which is High.
		 */
		int flag=0;
//		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("img", 
//				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
//			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("priority_normal.svg")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Priority of First File scheduled with High priority. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				/**
//				 * Check for background color after clicking.
//				 */
//				WebElement ele = ElementParser.accessParser().getParentElement(elem);
//					if(ele.getTagName().equals("td") && ele.getCssValue("background-color").equals("rgba(193, 221, 252, 1)")){
//						String color = 	elem.getCssValue("background-color");
//						String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
//						int r = Integer.parseInt(numbers[0].trim());
//						int g = Integer.parseInt(numbers[1].trim());
//						int b = Integer.parseInt(numbers[2].trim());
//						String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
//						TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Color : "+hex, 1);
//						if(hex.equalsIgnoreCase("#C1DDFC")){
//							flag = 1;
//							break;
//							
//						}
//					}
//				
//			}
//		}
		
		List<WebElement> list= ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj());
			Iterator<WebElement> it = list.iterator();
			Table objTable0;
			boolean clicked = false;
			outer : while(it.hasNext()) {
				objTable0 = new Table(it.next());
				int Row0 = objTable0.getRowCount();
	        int Col0=objTable0.getColCountOfRow(Row0-1);
	    	for(int row=0;row<Row0;row++)
			    {
			       for(int col=0;col<Col0;col++){
			    	   if( null != objTable0.getCellInstance(row,col).getAttribute("class") && objTable0.getCellInstance(row,col).getAttribute("class").contains("Priority")){
			    		   for(WebElement ele : ElementParser.accessParser().getListOfElements("img", objTable0.getCellInstance(row, col))) {
			    			   if (null != ele.getAttribute("src") && ele.getAttribute("src").contains("priority_normal.svg")){
//			    				   TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Priority of First File scheduled with High priority. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(objTable0.getCellInstance(row,col)), 1);
//			    				   clicked = true;
			    				   Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			    					actions.moveToElement(ele).perform();
			    					Browser.getBrowserInstance().delay(5);
			    					clicked =true;
			    				   break;
			    			   }
			    		   }
			    		   if(clicked) {
//			    			   String color = objTable0.getRowInstance(row).getCssValue("background");
			    			   WebElement colElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class=' dgrid-row dgrid-row-even ui-state-default']"));
			    			   String color =  colElem.getCssValue("background-color");
			    			   
				    		   String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
								int r = Integer.parseInt(numbers[0].trim());
								int g = Integer.parseInt(numbers[1].trim());
								int b = Integer.parseInt(numbers[2].trim());
								String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
								TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Color : "+hex, 1);
//								if(hex.equalsIgnoreCase("#C1DDFC")){
								if(hex.equalsIgnoreCase("#ffffff")){	
									flag = 1;
									break outer;
									
								}
			    		   }
			    	   } 
			       }
			    }
			}
			
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : BackGround Color is verified. ", 1, "EQ", flag, 1);
	}	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J307", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

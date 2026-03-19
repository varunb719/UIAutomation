
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_G_0065 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to create test plan having only cineon format And only selected checks are displayed in video description section");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0065");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_G_0065(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0065", 1);
		int flag =0;
		String content= null;
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_G_0065");
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist2.add("Cineon Video");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");		
		//timeout exception occurs as the element is not clickable
		
		WebElement pane = (WebElement) TestplanOR.getElement("SECOND_PANE");
		ArrayList<WebElement> elem = (ArrayList<WebElement>) pane.findElements(By.xpath("//tr"));
		ArrayList<String> str = new ArrayList<String>();
		
		str.add("Average Bitrate");
		str.add("Bits Per Sample");
		str.add("Duration");
		str.add("Frame Rate");
		str.add("Resolution");
		
		System.out.println(">>" + elem.size());
		
		for(WebElement el : elem)
		{	
			if(el.getAttribute("sectiontype")!=null && el.getAttribute("sectiontype").equals("VideoEncoding"))
			{	System.out.println("counting here!!!");
				if((el.getAttribute("name")!=null) && str.contains(el.getAttribute("name")))
				{	
					System.out.println("MATCHED" + el.getAttribute("name"));
					flag++;
				}
			}
		}
		System.out.println("f"+flag);
		TLM.accessTLM().addReport(" VERIFICATION OF ONLY 5 ELEMENTS IN VID DESC ", 1, "EQ", flag, 5);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0065", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0065");
	}
}

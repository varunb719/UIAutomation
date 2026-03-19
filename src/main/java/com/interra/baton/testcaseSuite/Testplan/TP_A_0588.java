
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.google.common.io.Files;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0588 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that only Left, Right and Center would be selected by default if user select Detection Mode=Channelwise in Silence. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0588");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0588(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0588", 1);
		Testplan.accessTestplan().openTestplan("Audio Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");

		Testplan.accessTestplan().ClickOnTestPlanCheck("Silence");
		Testplan.accessTestplan().OpenRelatedSettings();
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		
		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("td", elem);
		outer : for (WebElement e : list) {
			if (e.getAttribute("componentname") != null && e.getAttribute("componentname").equals("Detection Mode")) {
				for(WebElement desc: ElementParser.accessParser().getListOfDescendantElements(e)){
					
					if (desc.getAttribute("role") != null && desc.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_A_0588] :Clicking on dropdown to open the dropdown",
								1, "EQ", WebUtility.accessWebUtility().clickElement(desc) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
			
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			List<WebElement> list1 = new ArrayList<WebElement>();
			list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
			for (WebElement elem1 : list1) {
				if (elem1.getText().trim().equals("Channel wise")) {
					TLM.accessTLM().addReport(
							" [ REPORT | TP_A_0588] :Click to select " + elem1.getText() + "option", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					break;
				}
			}
			 eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			 elem = eleparser.getElementObj();
				flag=0;
			for(WebElement channels :ElementParser.accessParser().getListOfElements("input", elem)){
				System.out.println(channels.getAttribute("name"));
				System.out.println(channels.isSelected());
				if(flag==0 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Left") && channels.isSelected()){
					flag++;
				}
				if(flag==1 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Right") && channels.isSelected()){
					flag++;
				}
				if(flag==2 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Center") && channels.isSelected()){
					flag++;
				}
				if(flag==3 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Surround") && !channels.isSelected()){
					flag++;
					break;
				}
			}
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that only Left, Right and Center would be selected by default if user select Detection Mode=Channelwise in Silence. ", 1,
				"EQ", flag, 4);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1290 ..... ", 1);
		
	}
}
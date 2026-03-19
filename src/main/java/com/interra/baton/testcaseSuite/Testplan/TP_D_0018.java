package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Set;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0018 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can create 15-20 tags.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0018");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0018(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	ArrayList<String> tagname = new ArrayList<String>();

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0018", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();

		HashMap<String,String> tags=new HashMap<String,String>();
		tags.put("testtag_admin", "desc");
		tags.put("tag2","desc1");
		tags.put("tag3","desc");
		tags.put("tag4","desc1");
		tags.put("tag5","desc1");
		tags.put("tag6","desc1");
		tags.put("tag7","desc1");
		tags.put("tag8","desc1");
		tags.put("tag9","desc1");
		tags.put("tag10","desc1");
		tags.put("tag11","desc1");
		tags.put("tag12","desc1");
		tags.put("tag13","desc1");
		tags.put("tag14","desc1");
		for(String s: tags.keySet())
		{
		tagdetail.put(s,tags.get(s));
		tagname.add(s);
		Testplan.accessTestplan().createTag(tagdetail);
		/** Validate tag is saved **/
		try {
			String confirm = null;
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report| Testcase}: Tag saved:"+s, 1, "EQ",
					confirm.contains("Changes saved successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report | Testcase]: Tag saved" + e.getMessage(), 1, "EQ", 0, 1);
		}
		tagdetail.clear();
}
		WebElement element=null;
	WebElement	taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
	}
		}
		String tagname=element.getText();
		// Validate all tags saved
		Set<String> tag=tags.keySet();
		int ctr=0;
		for(String s:tag)
		{
			 if(tagname.contains(s))
			 {
				 ctr++;
			TLM.accessTLM().addReport("Report|Testcase]: Tag found"+s, 1, "EQ", tagname.contains(s) ? 1:0, 1);
		}
		}
		TLM.accessTLM().addReport("Report|Testcase]: All tags are present on tagbar",1,"EQ",tag.size()-ctr,0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0018", 1);
		Testplan.accessTestplan().deleteTag(tagname);
	}
}
	

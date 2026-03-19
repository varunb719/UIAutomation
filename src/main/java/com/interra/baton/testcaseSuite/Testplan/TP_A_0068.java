
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_A_0068 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the checks present in GXF container section..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0068");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0068(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
//		Copy any built in testplan 
		  TreeMap<String,TreeMap<String, String>> FormatTable = new TreeMap<String, TreeMap<String, String>>();
		  FormatTable=Testplan.accessTestplan().getLCDetailsForSpecificSection("Global Test Plan","GXF");	
		  String Map="{ANC Order={Check=false, Log=--}, Field Location Table (FLT)={Check=false, Log=true}, NTSC Drop Frame={Check=false, Log=--}, TimeCode Discontinuity={Check=false, Log=--}, TimeCode Track={Check=false, Log=false}}";
		  TreeMap<String,TreeMap<String, String>> Dict1= this.Converter(Map);
		  TLM.accessTLM().addReport("CURRENT MAP > " + FormatTable,1);
		  if(Dict1.equals(FormatTable)){
			  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0068 ] : Verify the checks present in GXF container section ",1,"EQ",1, 1);	
				return;
			 }
		  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0068 ] : Verify the checks present in GXF container section ",1,"EQ",0, 1);
	}
	public TreeMap<String,TreeMap<String, String>> Converter(String Map){
		TreeMap<String, TreeMap<String, String>> FormatTable1 = new TreeMap<String, TreeMap<String, String>>();
		String newmap = Map;
		newmap = newmap.replace("},", "},={");
		System.out.println(newmap);
		for(String str : newmap.split(",=")){
			TreeMap<String, String> innerdata = new TreeMap<String, String>(); 
			System.out.println(str);
			str = str.replace("{ ", "");
			str = str.replace("{", "");
			str = str.replace("=", "");
			str = str.replace("}", "");
			System.out.println(str);
			Pattern pattern1 = Pattern.compile("(.*)Check(.*), Log(.*)");
		    Matcher matcher = pattern1.matcher(str);
		    if(matcher.matches()){
		    	System.out.println(matcher.group(1).toString());
		    	System.out.println(matcher.group(2).toString());
		    	System.out.println(matcher.group(3).toString());
		    	innerdata.put("Check", matcher.group(2).toString());
		    	innerdata.put("Log", matcher.group(3).toString());
		    	FormatTable1.put(matcher.group(1).toString(), innerdata);
		    }
		    System.out.println(FormatTable1.toString());
		}
		
		return FormatTable1;
	}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0068 ..... ",1); 
     }
}
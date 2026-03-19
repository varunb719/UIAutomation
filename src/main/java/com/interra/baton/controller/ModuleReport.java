package com.interra.baton.controller;

import java.sql.ResultSet;
import java.util.HashMap;

public class ModuleReport {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String , String> hm = new HashMap<String , String>();
		try{
			String master = "";
			String tc,status, regid;
			String build= "0";
			
			//get all values of the test cases
			
			String query ="select testcaseid, status, guiregid from \"TESTPLAN\"";
			ResultSet rs = DBConnector.executeQ(query);
			while(rs.next())
			{		
				tc = rs.getString("testcaseid");
				if(!tc.equals("Base_State"))
				{
				status = rs.getString("status");
				regid = rs.getString("guiregid");
//				System.out.println("FOR " + tc + " STATUS " + status + " regid " + regid);
				
				build =DBConnector.fetchFirstValueFromQuery("select build from guiregressiontable where guiregid= " + regid);
				
				if(!(build==null))
				{	if(status.equals("PASSED"))
					{	if(hm.get(tc)==null || Integer.parseInt(hm.get(tc)) < Integer.parseInt(build))
						{	hm.put(tc,build.toString());
//							System.out.println(tc + " - " + build.toString());
						}
					}else
					{	if(hm.get(tc)==null)
							hm.put(tc, "0");
					}
				}
			}
			}
			
			//put latest execution build in the value in place of status
			
//			query ="select distinct testcaseid, max(guiregid) from \"TESTPLAN\" group by testcaseid having testcaseid in ( select testcaseid from \"TESTPLAN\" where status='PASSED') order by testcaseid";
//			rs = DBConnector.executeQ(query);
//			while(rs.next())
//			{
//				tc = rs.getString("testcaseid");
//				regid = rs.getString("max");
//				String build = DBConnector.fetchFirstValueFromQuery("select build from guiregressiontable where guiregid='" + regid + "'");
//				
//				hm.put(tc, build);
//			}
			
			System.out.println("RESULT");
			for(String key: hm.keySet())
			{
				System.out.println(key + " - " + hm.get(key));
			}
			
			DBConnector.disconnectDB();
			
			
		}catch(Exception e)
		{
			System.out.println("exception occured in listing the files which have errors"
					+ "!" + e.getMessage() + e.getStackTrace());
		}
	}

	
}

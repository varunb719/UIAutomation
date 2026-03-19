package com.interra.baton.library.appSpecificLib;

import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import com.google.cloud.Date;
import com.interra.baton.controller.TLM; 



public class GenerateMail {
	
	
	GenerateMail(){
		}
	
	public static void main(String[] args){
		try {
//			sendMail();
			} catch(Exception e){
				e.printStackTrace();
				}
		}
	
	public static void sendMail(String module, int passed, int failed, int total, String time, String Version,String McName,String FinishTime) throws UnknownHostException, ParseException {
		System.out.println("Called send mail function for the mail");
		String host = "192.168.4.2";
		String date1 = time.split("_")[1].replace(".", ":");
		String date2 = FinishTime.split("_")[1].replace(".", ":");
		
		String Finaldate1 = time.split("_")[0].replace(".", "-").replace("_", " ");
		String Finaldate2 = FinishTime.split("_")[0].replace(".", "-").replace("_", " ");
		
		SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		java.util.Date date11 = format1.parse(Finaldate1+" "+date1);
		java.util.Date date21 = format1.parse(Finaldate2+" "+date2);
		
		
		long difference = date21.getTime() - date11.getTime(); 
		// Calculating the difference in Hours
        long differenceInHours
            = (difference / (60 * 60 * 1000))
              % 24;
  
        // Calculating the difference in Minutes
        long differenceInMinutes
            = (difference / (60 * 1000)) % 60;
  
        // Calculating the difference in Seconds
        long differenceInSeconds
            = (difference / 1000) % 60;
  
        long difference_In_Years
        = (difference
           / (1000 * 60 * 60 * 24 * 365));

    long difference_In_Days
        = (difference
           / (1000 * 60 * 60 * 24))
          % 365;
        
        String ExecutionTime = difference_In_Years+"Years" +difference_In_Days + "Days"+ differenceInHours + " hours "
        + differenceInMinutes + " minutes "
        + differenceInSeconds + " Seconds.";
        // Printing the answer
//        System.out.println(
//            "Difference is " + differenceInHours + " hours "
//            + differenceInMinutes + " minutes "
//            + differenceInSeconds + " Seconds. ");
		
		Properties properties = System.getProperties();
		properties.setProperty("mail.smtp.host", host);
		Session session = Session.getDefaultInstance(properties);  
		try{
			MimeMessage message = new MimeMessage(session);  
			message.setFrom(new InternetAddress("BatonLogManager"));
			String To = null;

			To = "saurabhs@in.interrasystems.com,garima@in.interrasystems.com,pritpal@in.interrasystems.com,varunb@in.interrasystems.com";
			//To = "garima@in.interrasystems.com";
			message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(To));
			message.setSubject("Baton : Regression Execution Status.");
			StringBuilder sb = new StringBuilder();
			sb.append("Hi Team, <br>") ;
	        sb.append("PFB the execution status:");
	        sb.append("<html><head><style>table {  border-collapse: collapse;  width: 100%;}th, td {  text-align: left;  padding: 8px;}tr:nth-child(even) {background-color: #f2f2f2;}</style></head><body><div style=\"overflow-x:auto;\">  <table  border='2'>    <tr>      <th>Module Name</th>      <th>Version</th>      <th>IP</th>     <th>Passed</th>      <th>Failed</th>      <th>Total</th>      <th>Execution Time</th>    <th>Time</th> </tr>    <tr>      <td>"+
	        		module+"</td><td>"+
	        		Version+"</td>      <td>"+
	        		McName+"</td>      <td>"+
	        		passed+"</td>      <td>"+
	        		failed+"</td>      <td>"+
	        		total+"</td>      <td>"+
	        		ExecutionTime+"</td>      <td>"+
	        		time+"</td>    </tr>  </table></div><p>Regards, <br>Baton Log Manager.</p></body></html>");
	        message.setContent(sb.toString(), "text/html");
	        Transport.send(message);  
	        System.out.println("message sent successfully."); 
		}catch(Exception error){
			TLM.accessTLM().addReport("Exception during sending mail : " + error.toString(),1);
	    }
	}

}






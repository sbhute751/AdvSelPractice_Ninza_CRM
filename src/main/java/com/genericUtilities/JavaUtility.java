package com.genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

import org.apache.poi.ss.formula.functions.Days;

public class JavaUtility {
	
	public int toGetRandomNumber()
	{
		Random ran=new Random();
		int randomNum= ran.nextInt(500);
		return randomNum;
		
	}
	
	public String toGetRandomString()
	{
		String randomString = UUID.randomUUID().toString().replace("-", "");
		return randomString;
	}
	
	public String toGetExpectedDate(int days) {
		Date date = new Date();
		SimpleDateFormat sim= new SimpleDateFormat("dd-MM-yyyy");
		sim.format(date);
		Calendar cal= sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String datereq=sim.format(cal.getTime());
		return datereq;
		
		
	}
	

}

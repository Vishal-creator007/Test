package com.avaya.startup.util;

import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class CheckWorkingDayhours {

	public String Check_hours_opeartion(String ZoneID, String WorkingDays, String WorkTime) {

		System.out.println("ZoneID:" + ZoneID);
		System.out.println("WorkingDays:" + WorkingDays);
		System.out.println("WorkTime:" + WorkTime);

		String Result = "False";

		int hour;
		int minute;
		int second;
		int year;
		int day;

		try {

			Calendar NativeTime = new GregorianCalendar(TimeZone.getTimeZone(ZoneID));

			hour = NativeTime.get(Calendar.HOUR_OF_DAY);
			minute = NativeTime.get(Calendar.MINUTE);
			day = NativeTime.get(Calendar.DAY_OF_WEEK);

			DecimalFormat Dformatter = new DecimalFormat("00");

			String formatter = Dformatter.format(minute);

			System.out.println("minute:" + minute);

			String currentTime = String.valueOf(hour) + formatter;

			System.out.println("currentTime:" + currentTime);

			String[] Split_days = WorkingDays.split(",");
			String[] Split_hours = WorkTime.split(",");

			int length = Split_days.length;

			System.out.println("length:" + length);

			for (int i = 0; i < Split_days.length; i++) {

				if (Split_days[i].equalsIgnoreCase(Getday(day))) {

					String[] time = Split_hours[i].split("-");

					if (Integer.parseInt(time[0]) <= Integer.parseInt(currentTime)
							&& Integer.parseInt(time[1]) >= Integer.parseInt(currentTime)) {

						Result = "True";

					} else {

						Result = "False";

					}

				}

			}

		}

		catch (Exception e) {

			e.printStackTrace();

			System.out.println("e:" + e);
		}

		System.out.println("loop Result>>" + Result);
		return Result;

	}

	public String Getday(int day) {
		// TODO Auto-generated method stub

		String day_week = "";
		switch (day) {

		case 1:

			day_week = "Sunday";
			break;
		case 2:

			day_week = "Monday";
			break;
		case 3:

			day_week = "Tuesday";
			break;
		case 4:

			day_week = "Wednesday";
			break;
		case 5:

			day_week = "Thursday";
			break;
		case 6:

			day_week = "Friday";
			break;
		case 7:

			day_week = "Saturday";
			break;

		}

//		  System.out.println("day_week::"+day_week);

		return day_week;
	}

}
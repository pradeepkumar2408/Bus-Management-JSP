package com.wipro.bus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;

public class ScheduleDAO {
	Connection con = DBUtil.getDBConnection();
	public String createSchedule(ScheduleBean scheduleBean) {
		int res = 0;
		try {
		PreparedStatement pst = con.prepareStatement("INSERT INTO SCHEDULE_TBL VALUES(?,?,?,?,?)");
		pst.setString(1, scheduleBean.getScheduleId());
		pst.setString(2, scheduleBean.getSource());
		pst.setString(3, scheduleBean.getDestination());
		pst.setString(4, scheduleBean.getStartTime());
		pst.setString(5, scheduleBean.getArrivalTime());
		
		res = pst.executeUpdate();
		}catch(SQLException e) {
			e.printStackTrace();		
	}
		if(res == 0)
			return "FAIL";
		return "SUCCESS";
	}
	
	public String generateID(String source, String destination) {
		String sequence = "",res = "";
		res +=source.substring(0,2);
		res +=destination.substring(0,2);
		res = res.toUpperCase();
		try {
			PreparedStatement pst = con.prepareStatement("SELECT SCHEDULE_SEQ.NEXTVAL FROM dual");
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				sequence = rs.getString(1);
			}
			res += String.format("%04d", Integer.parseInt(sequence));
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	public ArrayList<ScheduleBean> viewSchedule(String source, String destination){
		ArrayList<ScheduleBean> arr= new ArrayList<>();
		try {
			PreparedStatement pst = con.prepareStatement("SELECT * FROM SCHEDULE_TBL WHERE source = ? AND destination = ?");
			pst.setString(1, source);
			pst.setString(2, destination);
			ResultSet rs = pst.executeQuery();
			while(rs.next()) {
				ScheduleBean sb = new ScheduleBean(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));
				arr.add(sb);
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		if(arr.isEmpty())
		    return null;

		return arr;
	}
}

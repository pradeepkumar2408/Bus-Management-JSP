package com.wipro.bus.service;

import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;

public class Administrator {
	ScheduleDAO dao = new ScheduleDAO();
	public String addSchedule(ScheduleBean scheduleBean) throws InvalidInputException{
		if(scheduleBean == null) {
			throw new InvalidInputException();
		}
		if(scheduleBean.getSource().trim().isEmpty() ||
				   scheduleBean.getDestination().trim().isEmpty()) {
				    throw new InvalidInputException();
				}
		if(scheduleBean.getSource().length() < 2 || scheduleBean.getDestination().length() < 2) {
			throw new InvalidInputException();
		}
		if(scheduleBean.getSource().equalsIgnoreCase(scheduleBean.getDestination()) ) {
			throw new InvalidInputException();
		}
		String id = dao.generateID(scheduleBean.getSource(),scheduleBean.getDestination());
		scheduleBean.setScheduleId(id);
		return dao.createSchedule(scheduleBean);
	}
	
	public ArrayList<ScheduleBean> viewSchedule(String source, String destination) {
		if(source == null || destination == null) {
			return null;
		}
		if(source.equals(destination)) {
			return null;
		}
		return dao.viewSchedule(source, destination);
	}
}

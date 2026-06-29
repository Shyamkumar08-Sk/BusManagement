package com.wipro.bus.service;

import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;

public class Administrator {

	public String addSchedule(ScheduleBean scheduleBean) throws InvalidInputException {

	    if(scheduleBean != null) {

	        if(scheduleBean.getSource() != null &&
	           !scheduleBean.getSource().trim().equals("") &&
	           scheduleBean.getDestination() != null &&
	           !scheduleBean.getDestination().trim().equals("") &&
	           scheduleBean.getSource().length() > 2 &&
	           scheduleBean.getDestination().length() > 2) {

	            if(scheduleBean.getSource().equals(scheduleBean.getDestination())) {
	                return "Source and Destination are Same";
	            }

	            ScheduleDAO sb = new ScheduleDAO();
	            String res = sb.generateID(scheduleBean.getSource(),
	                                       scheduleBean.getDestination());

	            scheduleBean.setScheduleId(res);

	            return sb.createSchedule(scheduleBean);
	        }
	    }

	    return "fail";
	}



	public ArrayList<ScheduleBean> viewSchedule(String source, String destination) throws InvalidInputException {

		if (source == null || destination == null || source.trim().isEmpty() || destination.trim().isEmpty()) {
			throw new InvalidInputException();
			
		}

		ScheduleDAO dao = new ScheduleDAO();

		return dao.viewSchedule(source, destination);

	}

}
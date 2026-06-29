package com.wipro.bus.servlets;

import java.io.IOException;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;
import com.wipro.bus.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlets extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String operation = request.getParameter("operation");

			if (operation.equals("newSchedule")) {
				
				String result = addSchedule(request);
				
				if (result.equals("SUCCESS")) {
					response.sendRedirect("success.jsp");
				} else {
					response.sendRedirect("errorInserting.html");
				}

			}

			else if (operation.equals("viewSchedule")) {

				ArrayList<ScheduleBean> list = viewSchedule(request);

				if (list == null || list.isEmpty()) {
					request.setAttribute("message", "No matching schedules exists! Please try again!");
					
					RequestDispatcher rd = request.getRequestDispatcher("displaySchedule.jsp");

					rd.forward(request, response);
				} else {

					request.setAttribute("scheduleList", list);

					RequestDispatcher rd = request.getRequestDispatcher("displaySchedule.jsp");

					rd.forward(request, response);
				}

				
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public String addSchedule(HttpServletRequest request) throws InvalidInputException {

		ScheduleBean scheduleBean = new ScheduleBean();

		String source = request.getParameter("Source");
		scheduleBean.setSource(source);

		String Destination = request.getParameter("Destination");
		scheduleBean.setDestination(Destination);

		String StartTime = request.getParameter("StartTime");
		scheduleBean.setStartTime(StartTime);

		String ArrivalTime = request.getParameter("ArrivalTime");
		scheduleBean.setArrivalTime(ArrivalTime);

		Administrator administrator = new Administrator();

		String result = administrator.addSchedule(scheduleBean);

		return result;

	}

	public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request) throws InvalidInputException {

		String source = request.getParameter("source");
		
		String destination = request.getParameter("destination");

		Administrator administrator = new Administrator();
		ArrayList<ScheduleBean> scheduleList = administrator.viewSchedule(source, destination);

		return scheduleList;

	}

}
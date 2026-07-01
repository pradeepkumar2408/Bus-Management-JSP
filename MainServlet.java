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
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Administrator ad = new Administrator();

	public String addSchedule(HttpServletRequest request) throws InvalidInputException {
		ScheduleBean sb = new ScheduleBean();
		sb.setSource(request.getParameter("source"));
		sb.setDestination(request.getParameter("destination"));
		sb.setStartTime(request.getParameter("startTime"));
		sb.setArrivalTime(request.getParameter("arrivalTime"));

		return ad.addSchedule(sb);
	}

	public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request) {
		return ad.viewSchedule(request.getParameter("source"), request.getParameter("destination"));
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String action = request.getParameter("operation");
			if (action.equals("newSchedule")) {
				String res = addSchedule(request);
				if (res.equals("SUCCESS")) {
					RequestDispatcher rd = request.getRequestDispatcher("/success.jsp");
					rd.forward(request, response);
					response.sendRedirect("success.jsp");
				} else {
					RequestDispatcher rd = request.getRequestDispatcher("/errorInserting.html");
					rd.forward(request, response);
					response.sendRedirect("errorInserting.html");
				}
			}
			if (action.equals("viewSchedule")) {
				ArrayList<ScheduleBean> scheduleList = viewSchedule(request);
				if (scheduleList == null) {
					request.setAttribute("message", "No matching schedules exists Please try again!");
				}
				request.setAttribute("List",scheduleList);	
				RequestDispatcher rd = request.getRequestDispatcher("/displaySchedule.jsp");
				rd.forward(request, response);
			}
		} catch (InvalidInputException e) {
		    request.setAttribute("message", "INVALID INPUT");
		    RequestDispatcher rd =
		            request.getRequestDispatcher("/errorInserting.html");
		    rd.forward(request, response);
		}
	}

}

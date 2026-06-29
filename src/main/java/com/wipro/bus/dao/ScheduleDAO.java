package com.wipro.bus.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;
import com.wipro.bus.util.InvalidInputException;

public class ScheduleDAO {
	
	private static Connection con;

	public String createSchedule(ScheduleBean scheduleBean) throws InvalidInputException {

		try {
			con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO SCHEDULE_TBL VALUES(?,?,?,?,?)");

			ps.setString(1, scheduleBean.getScheduleId());
			ps.setString(2, scheduleBean.getSource());
			ps.setString(3, scheduleBean.getDestination());
			ps.setString(4, scheduleBean.getStartTime());
			ps.setString(5, scheduleBean.getArrivalTime());
			int su = ps.executeUpdate();
			if (su < 1) {
				return "FAIL";
			} else {
				return "SUCCESS";
			}

		} catch (Exception e) {
			System.out.println(e);
			return "FAIL";
		}

	}

	public String generateID(String source, String destination) throws InvalidInputException {

		try {
			con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("SELECT schedule_seq.NEXTVAL FROM dual");

			ResultSet rs = ps.executeQuery();

			int seqno = 0;
			if (rs.next()) {
				seqno = rs.getInt(1);
			}

			String src = source.substring(0, 2).toUpperCase();
			String dest = destination.substring(0, 2).toUpperCase();
			String scheduleId = src + dest + seqno;

			return scheduleId;
			
		} catch (Exception e) {
			System.out.println(e);
		}

		return null;
	}

	public ArrayList<ScheduleBean> viewSchedule(String source, String destination) throws InvalidInputException {

		ArrayList<ScheduleBean> arrayList = new ArrayList<>();
		try {
			con = DBUtil.getConnection();
			PreparedStatement ps = con
					.prepareStatement("select * from schedule_tbl where source = ? and destination = ?");
			ps.setString(1, source);
			ps.setString(2, destination);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ScheduleBean sb = new ScheduleBean();

				sb.setScheduleId(rs.getString(1));
				sb.setSource(rs.getString(2));
				sb.setDestination(rs.getString(3));
				sb.setStartTime(rs.getString(4));
				sb.setArrivalTime(rs.getString(5));

				arrayList.add(sb);
			}
			return arrayList;
		}

		catch (Exception e) {
			System.out.println(e);
		}

		return arrayList;
	}

}
package com.wipro.weather.service;
import java.util.Date;
import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;

public class Administrator {
    WeatherDAO weatherDao ;
    public String addForecast(WeatherBean weatherBean) {
    	weatherDao = new WeatherDAO();
        Date today = new Date();
        if(weatherBean == null) {
            return "INVALID INPUT";
        }
        if(weatherBean.getLocation() == null ||weatherBean.getLocation().trim().length() <= 2) {
            return "INVALID LOCATION";
        }
        if(weatherBean.getDate() == null) {
            return "INVALID DATE";
        }

        if(!weatherBean.getDate().after(today)) {
            return "INVALID DATE";
        }

        if(weatherDao.reportExists(weatherBean.getLocation(),weatherBean.getDate())) {
            return "ALREADY EXISTS";
        }
        String reportId =weatherDao.generateReportID(weatherBean.getLocation(),
                weatherBean.getDate());
        weatherBean.setReportId(reportId);
        String result = weatherDao.createForecast(weatherBean);
        if(result.equals(weatherBean.getReportId())) {
            return "SUCCESS";
        }
        return "FAILURE";
    }
    public WeatherBean viewForecast(String location,Date date) {
    	weatherDao = new WeatherDAO();
    	return weatherDao.fetchForecast(location, date);
    	
    }

}
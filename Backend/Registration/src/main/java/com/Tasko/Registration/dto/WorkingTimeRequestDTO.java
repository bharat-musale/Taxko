package com.Tasko.Registration.dto;

public class WorkingTimeRequestDTO
{
    private String name;

    private String startTime;

    private String endTime;

    private String date;

    private String totalHours;

    public WorkingTimeRequestDTO() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTotalHours() {
        return totalHours;
    }

    public void setTotalHours(String totalHours) {
        this.totalHours = totalHours;
    }

    public WorkingTimeRequestDTO(String name, String startTime, String endTime, String date, String totalHours) {
        this.name = name;
        this.startTime = startTime;
        this.endTime = endTime;
        this.date = date;
        this.totalHours = totalHours;
    }
}

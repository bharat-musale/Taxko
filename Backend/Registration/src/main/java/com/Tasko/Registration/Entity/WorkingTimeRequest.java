package com.Tasko.Registration.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class WorkingTimeRequest
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


    private String daydate;

    private String startTime;
    private String endTime;

    private Long userid;

    private Long subid;

    private String category;


    private String pan;


	public Long getId() {
		return id;
	}


	public String getName() {
		return name;
	}


	public String getDaydate() {
		return daydate;
	}


	public String getStartTime() {
		return startTime;
	}


	public String getEndTime() {
		return endTime;
	}


	public Long getUserid() {
		return userid;
	}


	public Long getSubid() {
		return subid;
	}


	public String getCategory() {
		return category;
	}


	public String getPan() {
		return pan;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public void setName(String name) {
		this.name = name;
	}


	public void setDaydate(String daydate) {
		this.daydate = daydate;
	}


	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}


	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}


	public void setUserid(Long userid) {
		this.userid = userid;
	}


	public void setSubid(Long subid) {
		this.subid = subid;
	}


	public void setCategory(String category) {
		this.category = category;
	}


	public void setPan(String pan) {
		this.pan = pan;
	}


	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("WorkingTimeRequest [id=");
		builder.append(id);
		builder.append(", name=");
		builder.append(name);
		builder.append(", daydate=");
		builder.append(daydate);
		builder.append(", startTime=");
		builder.append(startTime);
		builder.append(", endTime=");
		builder.append(endTime);
		builder.append(", userid=");
		builder.append(userid);
		builder.append(", subid=");
		builder.append(subid);
		builder.append(", category=");
		builder.append(category);
		builder.append(", pan=");
		builder.append(pan);
		builder.append(", getId()=");
		builder.append(getId());
		builder.append(", getName()=");
		builder.append(getName());
		builder.append(", getDaydate()=");
		builder.append(getDaydate());
		builder.append(", getStartTime()=");
		builder.append(getStartTime());
		builder.append(", getEndTime()=");
		builder.append(getEndTime());
		builder.append(", getUserid()=");
		builder.append(getUserid());
		builder.append(", getSubid()=");
		builder.append(getSubid());
		builder.append(", getCategory()=");
		builder.append(getCategory());
		builder.append(", getPan()=");
		builder.append(getPan());
		builder.append(", getClass()=");
		builder.append(getClass());
		builder.append(", hashCode()=");
		builder.append(hashCode());
		builder.append(", toString()=");
		builder.append(super.toString());
		builder.append("]");
		return builder.toString();
	}


	public WorkingTimeRequest(Long id, String name, String daydate, String startTime, String endTime, Long userid,
			Long subid, String category, String pan) {
		super();
		this.id = id;
		this.name = name;
		this.daydate = daydate;
		this.startTime = startTime;
		this.endTime = endTime;
		this.userid = userid;
		this.subid = subid;
		this.category = category;
		this.pan = pan;
	}


	public WorkingTimeRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

    
}
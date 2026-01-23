package com.abhi.it.request;

import lombok.Data;
@Data
public class TaskRequest {
	private String taskname;
	private String date;
	private String time;
	private Integer userId;

}

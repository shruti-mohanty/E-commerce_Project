package com.cg.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ErrorMessageDto {
	private String errMsg;
	private LocalDateTime timeStamp;
	private String status;
	private Map<String,List<String>> errMap;
	
	
	public String getErrMsg() {
		return errMsg;
	}
	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
	}
	public LocalDateTime getTimeStamp() {
		return timeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		this.timeStamp = timeStamp;
	}
	public String getStatus() {
		return status;
	}
	public Map<String, List<String>> getErrMap() {
		return errMap;
	}
	public void setErrMap(Map<String, List<String>> errMap) {
		this.errMap = errMap;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
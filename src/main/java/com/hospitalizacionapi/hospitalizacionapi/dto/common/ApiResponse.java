package com.hospitalizacionapi.hospitalizacionapi.dto.common;

public class ApiResponse<T> {
	private String status;
	private String msg;
	private T data;

	public ApiResponse() {
	}

	public ApiResponse(String status, String msg, T data) {
		this.status = status;
		this.msg = msg;
		this.data = data;
	}

	public static <T> ApiResponse<T> success(String msg, T data) {
		return new ApiResponse<>("success", msg, data);
	}

	public static <T> ApiResponse<T> error(String msg) {
		return new ApiResponse<>("error", msg, null);
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
}

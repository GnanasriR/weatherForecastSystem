package com.wipro.weather.util;

public class InvalidInputException extends Exception {
	String message;
	public InvalidInputException(String message) {
		this.message = message;
	}
	@Override
	public String toString() {
		return "InvalidInputException [message=" + message + "]";
	}
}

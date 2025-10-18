package com.gorkemkilic.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessage {

	private MessageType messageType;
	
	private String ofStatic;
	
	public String preareErrorMessage() {
		StringBuilder builder = new StringBuilder();
		builder.append(messageType.getMessage());
		if(ofStatic!=null) {
			builder.append(" : "+ofStatic);
		}
		return builder.toString();
	}
}

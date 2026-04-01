package com.areyoudifferent.areYouDiferentApi.service.exceptions;

public class UserAlreadyCommentedException extends RuntimeException{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UserAlreadyCommentedException() {
		super("you has already commented in this article, please if want changes update your last comment");
	}
}

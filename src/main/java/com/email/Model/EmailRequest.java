package com.email.Model;

public class EmailRequest {

	private String title;
	private String subject;
	private String body;
	private String recipentEmail;
	public EmailRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmailRequest(String title, String subject, String body, String recipentEmail) {
		super();
		this.title = title;
		this.subject = subject;
		this.body = body;
		this.recipentEmail = recipentEmail;
	}
	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}
	/**
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	/**
	 * @return the subject
	 */
	public String getSubject() {
		return subject;
	}
	/**
	 * @param subject the subject to set
	 */
	public void setSubject(String subject) {
		this.subject = subject;
	}
	/**
	 * @return the body
	 */
	public String getBody() {
		return body;
	}
	/**
	 * @param body the body to set
	 */
	public void setBody(String body) {
		this.body = body;
	}
	/**
	 * @return the recipentEmail
	 */
	public String getRecipentEmail() {
		return recipentEmail;
	}
	/**
	 * @param recipentEmail the recipentEmail to set
	 */
	public void setRecipentEmail(String recipentEmail) {
		this.recipentEmail = recipentEmail;
	}
	
	
}

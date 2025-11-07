package com.email.Service;

import org.springframework.web.multipart.MultipartFile;

import com.email.Model.EmailRequest;

public interface EmailService {
	
	public Boolean sendEmail(EmailRequest emailRequest)throws Exception;
	
	public void sendEmailAndAttachment(String email,MultipartFile file) throws Exception;

}

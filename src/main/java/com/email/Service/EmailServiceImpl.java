package com.email.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.email.Model.EmailRequest;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.mail.internet.MimeMessage;
@Service
public class EmailServiceImpl implements EmailService{

	@Autowired
	private JavaMailSender mailSender;
	@Override
	public Boolean sendEmail(EmailRequest emailRequest) throws Exception {
		MimeMessage message=mailSender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message);
		helper.setFrom("gulsherplusali@gmail.com",emailRequest.getTitle());
		helper.setTo(emailRequest.getRecipentEmail());
		helper.setSubject(emailRequest.getSubject());
		helper.setText(emailRequest.getBody(),true);
		mailSender.send(message);
		return true;
	}
	@Override
	public void sendEmailAndAttachment(String email, MultipartFile file) throws Exception {
		
		ObjectMapper mapper=new ObjectMapper();
		EmailRequest emailRequest=mapper.readValue(email, EmailRequest.class);
		MimeMessage message=mailSender.createMimeMessage();
		MimeMessageHelper helper=new MimeMessageHelper(message,true);
		
		helper.setFrom("gulsherplusali@gmail.com",emailRequest.getTitle());
		helper.setTo(emailRequest.getRecipentEmail());
		helper.setSubject(emailRequest.getSubject());
		helper.setText(emailRequest.getBody(),true);
		
		if(file!=null)
		{
			ByteArrayResource byte1=new ByteArrayResource(file.getBytes());
			helper.addAttachment(file.getOriginalFilename(), byte1);
		}
		mailSender.send(message);
		
	}

}

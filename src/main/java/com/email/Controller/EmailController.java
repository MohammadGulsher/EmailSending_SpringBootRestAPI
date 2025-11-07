package com.email.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.email.Model.EmailRequest;
import com.email.Service.EmailService;

@RestController
public class EmailController {
	
	@Autowired
	private EmailService emailService;
	@PostMapping("/send-email")
	public ResponseEntity<?> sendMail(@RequestBody EmailRequest emailRequest)
	{
		try {
			emailService.sendEmail(emailRequest);
			return new ResponseEntity<>("Email Send Success",HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>("Email send Failed",HttpStatus.OK);
		}
	}
	
	@PostMapping("/email")
	public ResponseEntity<?> sendEmailAndAttachment(@RequestParam String email,
			MultipartFile file)
	{
		try {
			emailService.sendEmailAndAttachment(email, file);
			return new ResponseEntity<>("",HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<>("",HttpStatus.OK);
		}
		
	}

}

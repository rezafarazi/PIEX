package com.sorapp.jowncms.jowncms;

import com.sorapp.jowncms.jowncms.Service.SMTP.Mail;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class JowncmsApplicationTests {

	@Test
	void EmailTest()
	{

		Mail mail=new Mail();
		mail.SendSimpleEmail("test@example.com","reza test message","Hello it`s just a test message for test server :)");

	}

}

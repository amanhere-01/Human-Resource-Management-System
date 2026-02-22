package hrms.core.abstracts;

import hrms.core.utilities.Result;

public interface MailVerificationService {
	
	Result mailVerication(String email);

}

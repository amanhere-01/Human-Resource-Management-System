package hrms.core.concretes;

import org.springframework.stereotype.Service;

import hrms.core.abstracts.MailVerificationService;
import hrms.core.utilities.Result;
import hrms.core.utilities.SuccessResult;

@Service
public class MailVerificatiınManager implements MailVerificationService{

	@Override
	public Result mailVerication(String email) {
		return new SuccessResult("Email verified.");
	}

}

package hrms.core.concretes;

import org.springframework.stereotype.Service;
import hrms.core.abstracts.HrConfirmaitonService;
import hrms.core.utilities.Result;
import hrms.core.utilities.SuccessResult;
import hrms.entity.Employer;

@Service
public class HrConfirmationManager implements HrConfirmaitonService {

	@Override
	public Result isConfirm(Employer employer) {
		return new SuccessResult("accepted");
	}

}

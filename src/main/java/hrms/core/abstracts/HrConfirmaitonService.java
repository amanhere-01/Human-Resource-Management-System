package hrms.core.abstracts;

import hrms.core.utilities.Result;
import hrms.entity.Employer;

public interface HrConfirmaitonService {
	
	public Result isConfirm(Employer employer);

}

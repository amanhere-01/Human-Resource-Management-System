package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.JobSeekerDto;
import hrms.dto.request.JobSeekerRegisterRequest;

public interface JobSeekerService {
	
	Result register(JobSeekerRegisterRequest request);

	DataResult<List<JobSeekerDto>> getAll();

}

package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.JobPositionDto;
import hrms.dto.request.CreateJobPositionRequest;

public interface JobPositonService {
	
	Result add(CreateJobPositionRequest request);

	DataResult<List<JobPositionDto>> getAll();

}

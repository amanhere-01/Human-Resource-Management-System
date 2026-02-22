package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.JobApplicationDto;
import hrms.dto.request.ApplyJobRequest;
import hrms.dto.request.UpdateApplicationStatusRequest;

public interface JobApplicationService {

	Result apply(ApplyJobRequest request);

	Result updateStatus(UpdateApplicationStatusRequest request);

	DataResult<List<JobApplicationDto>> getByAdvertisement(Integer jobAdvertisementId);

	DataResult<List<JobApplicationDto>> getByJobSeeker(Integer jobSeekerId);
}

package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.EmployerDto;
import hrms.dto.request.EmployerRegisterRequest;

public interface EmployerService {

	Result register(EmployerRegisterRequest request);

	DataResult<List<EmployerDto>> getAll();

}

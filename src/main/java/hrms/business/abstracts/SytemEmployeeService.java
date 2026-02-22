package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.entity.SystemEmployee;

public interface SytemEmployeeService {
	
	DataResult<List<SystemEmployee>> getAll();

	Result add(SystemEmployee systemEmployee);

}

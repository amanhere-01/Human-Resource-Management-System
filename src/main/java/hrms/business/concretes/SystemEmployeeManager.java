package hrms.business.concretes;

import java.util.List;

import org.springframework.stereotype.Service;

import hrms.business.abstracts.SytemEmployeeService;
import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.core.utilities.SuccessDataResult;
import hrms.core.utilities.SuccessResult;
import hrms.entity.SystemEmployee;
import hrms.repository.SystemEmployeeDao;

@Service
public class SystemEmployeeManager implements SytemEmployeeService {
	private SystemEmployeeDao systemEmployeeDao;

	public SystemEmployeeManager(SystemEmployeeDao systemEmployeeDao) {
		super();
		this.systemEmployeeDao = systemEmployeeDao;
	}

	@Override
	public DataResult<List<SystemEmployee>> getAll() {
		return new SuccessDataResult<List<SystemEmployee>>(this.systemEmployeeDao.findAll(), "system employee listed");
	}

	@Override
	public Result add(SystemEmployee systemEmployee) {
		this.systemEmployeeDao.save(systemEmployee);
		return new SuccessResult("System employee added.");
	}
}

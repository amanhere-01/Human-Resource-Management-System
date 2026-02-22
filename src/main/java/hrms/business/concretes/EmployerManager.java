package hrms.business.concretes;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import hrms.business.abstracts.EmployerService;
import hrms.core.utilities.DataResult;
import hrms.core.utilities.ErrorResult;
import hrms.core.utilities.Result;
import hrms.core.utilities.SuccessDataResult;
import hrms.core.utilities.SuccessResult;
import hrms.dto.EmployerDto;
import hrms.dto.request.EmployerRegisterRequest;
import hrms.entity.Employer;
import hrms.repository.EmployerDao;

@Service
public class EmployerManager implements EmployerService {

	private final EmployerDao employerDao;
	private final PasswordEncoder passwordEncoder;

	public EmployerManager(EmployerDao employerDao, PasswordEncoder passwordEncoder) {
		this.employerDao = employerDao;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public Result register(EmployerRegisterRequest request) {
		if (!request.getPassword().equals(request.getConfirmPassword())) {
			return new ErrorResult("Passwords do not match.");
		}
		if (employerDao.findByEmail(request.getEmail()).isPresent()) {
			return new ErrorResult("Email is already in use.");
		}

		Employer e = new Employer();
		e.setCompanyName(request.getCompanyName());
		e.setCompanyWebPage(request.getCompanyWebPage());
		e.setEmail(request.getEmail());
		e.setPhoneNumber(request.getPhoneNumber());
		e.setPassword(passwordEncoder.encode(request.getPassword()));
		employerDao.save(e);

		return new SuccessResult("Employer registered.");
	}

	@Override
	public DataResult<List<EmployerDto>> getAll() {
		var list = employerDao.findAll().stream().map(e -> new EmployerDto(e.getId(), e.getCompanyName(),
				e.getCompanyWebPage(), e.getEmail(), e.getPhoneNumber())).toList();
		return new SuccessDataResult<>(list, "Employers listed.");
	}
}

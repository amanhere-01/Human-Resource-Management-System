package hrms.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hrms.business.abstracts.EmployerService;
import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.EmployerDto;
import hrms.dto.request.EmployerRegisterRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employers")
public class EmployersController {

	private final EmployerService employerService;

	public EmployersController(EmployerService employerService) {
		this.employerService = employerService;
	}

	@PostMapping("/register")
	public Result register(@Valid @RequestBody EmployerRegisterRequest request) {
		return employerService.register(request);
	}

	@GetMapping("/getAll")
	public DataResult<List<EmployerDto>> getAll() {
		return employerService.getAll();
	}

}

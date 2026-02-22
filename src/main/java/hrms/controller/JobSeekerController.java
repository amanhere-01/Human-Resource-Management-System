package hrms.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hrms.business.abstracts.JobSeekerService;
import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.JobSeekerDto;
import hrms.dto.request.JobSeekerRegisterRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidateController")
public class JobSeekerController {

	private final JobSeekerService jobSeekerService;

	public JobSeekerController(JobSeekerService jobSeekerService) {
		this.jobSeekerService = jobSeekerService;
	}

	@PostMapping("/register")
	public Result register(@Valid @RequestBody JobSeekerRegisterRequest request) {
		return jobSeekerService.register(request);
	}

	@GetMapping("/getAll")
	public DataResult<List<JobSeekerDto>> getAll() {
		return jobSeekerService.getAll();
	}

}

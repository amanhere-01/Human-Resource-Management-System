package hrms.business.abstracts;

import java.util.List;

import hrms.core.utilities.DataResult;
import hrms.core.utilities.Result;
import hrms.dto.CityDto;
import hrms.dto.request.CreateCityRequest;

public interface CityService {

	Result add(CreateCityRequest request);

	DataResult<List<CityDto>> getAll();

}

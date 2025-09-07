package com.synergisticit.service;



import java.util.List;

import com.synergisticit.domain.Airlines;

public interface AirlinesService  {
	
	Airlines saveAirlines(Airlines airlines);
	Airlines getAirlinesById(Long airlinesId);
	List<Airlines>getAllAirlines();
	Airlines updateById(Long airlinesId);
	Airlines getAirlinesByCode(String airlinesCode);
	void deleteById(Long airlinesId);

}

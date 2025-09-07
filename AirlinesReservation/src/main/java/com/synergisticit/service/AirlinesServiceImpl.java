package com.synergisticit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.synergisticit.domain.Airlines;
import com.synergisticit.repository.AirlinesRepository;

@Service
public class AirlinesServiceImpl implements AirlinesService {
   @Autowired AirlinesRepository airlinesRepository;
	@Override
	public Airlines saveAirlines(Airlines airlines) {
		
		return airlinesRepository.save(airlines);
	}

	@Override
	public Airlines getAirlinesById(Long airlinesId) {
		
		return airlinesRepository.getById(airlinesId);
	}

	@Override
	public List<Airlines> getAllAirlines() {
		
		return airlinesRepository.findAll();
	}

	@Override
	public Airlines updateById(Long airlinesId) {
		
		return airlinesRepository.findById(airlinesId).get();
	}

	@Override
	public Airlines getAirlinesByCode(String airlinesCode) {
		
		return airlinesRepository.findByAirlinesCode(airlinesCode);
	}

	@Override
	public void deleteById(Long airlinesId) {
		airlinesRepository.deleteById(airlinesId);
		
	}

}

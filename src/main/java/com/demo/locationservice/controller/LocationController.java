package com.demo.locationservice.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.locationservice.dto.FareRequestDto;
import com.demo.locationservice.dto.FareResponseDto;
import com.demo.locationservice.service.LocationService;

@RestController 
@RequestMapping("/locations")
public class LocationController {
	
	@Autowired
	private LocationService locationservice;
	
	@PostMapping("/estimate-fare")
	public ResponseEntity<FareResponseDto> estimateFare(@RequestBody FareRequestDto dto){
		return ResponseEntity.ok(locationservice.calculateFares(dto));	
	}
	
	@GetMapping("/nearest-rider")
	public ResponseEntity<Map <String, Object>> getNearestRider(@RequestParam String pickup) {
		return ResponseEntity.ok(locationservice.getNearestRiderLocation(pickup));
	}
}

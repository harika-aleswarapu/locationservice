package com.demo.locationservice.service;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import com.demo.locationservice.dto.FareRequestDto;
import com.demo.locationservice.dto.FareResponseDto;

@Service
public class LocationService {
	public  FareResponseDto calculateFares(FareRequestDto dto) {
		double km = dto.getDistanceKm() > 0 ? dto.getDistanceKm() : 5.0;
		Map<String, Double> fares = new LinkedHashMap<>();
		fares.put("BIKE", Math.round((20.0 + km * 7.0) * 100.0) / 100.0);
        fares.put("AUTO", Math.round((30.0 + km * 11.0) * 100.0) / 100.0);
        fares.put("CAB",  Math.round((50.0 + km * 16.0) * 100.0) / 100.0);

        return new FareResponseDto(
                dto.getPickupLocation(),
                dto.getDropLocation(),
                km,
                fares
        );
	}
	
	public Map<String, Object> getNearestRiderLocation(String pickupLocation) {
		Map<String, Object> response = new LinkedHashMap<>();
		response.put("pickupLocation", pickupLocation);
		response.put("nearestRiderId", 101);
		response.put("etaMinutes", 4);
		response.put("latitude", 17.3850);
		response.put("longitude", 78.4867);
		
		return response;
		
	}
}

package com.demo.locationservice.dto;

import java.util.Map;

public class FareResponseDto {
	private String pickupLocation;
	private String dropLocation;
	private double distanceKm;
	private Map<String, Double> estimatedFares;
	
	public FareResponseDto(String pickupLocation, String dropLocation, double distanceKm,
			Map<String, Double> estimatedFares) {
		super();
		this.pickupLocation = pickupLocation;
		this.dropLocation = dropLocation;
		this.distanceKm = distanceKm;
		this.estimatedFares = estimatedFares;
	}

	public String getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getDropLocation() {
		return dropLocation;
	}

	public void setDropLocation(String dropLocation) {
		this.dropLocation = dropLocation;
	}

	public double getDistanceKm() {
		return distanceKm;
	}

	public void setDistanceKm(double distanceKm) {
		this.distanceKm = distanceKm;
	}

	public Map<String, Double> getEstimatedFares() {
		return estimatedFares;
	}

	public void setEstimatedFares(Map<String, Double> estimatedFares) {
		this.estimatedFares = estimatedFares;
	}
	
	
}

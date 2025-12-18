package com.insurance.twoWheelerInc_service.dto;

public class TwoWheelerInsuranceRequestDTO {
	private BikeDetailsDTO bikeDetails;
	private BikeLocationDetailsDTO locationDetails;
	private BikeAdditionalDetailsDTO additionalDetails;

	public BikeDetailsDTO getBikeDetails() {
		return bikeDetails;
	}

	public void setBikeDetails(BikeDetailsDTO bikeDetails) {
		this.bikeDetails = bikeDetails;
	}

	public BikeLocationDetailsDTO getLocationDetails() {
		return locationDetails;
	}

	public void setLocationDetails(BikeLocationDetailsDTO locationDetails) {
		this.locationDetails = locationDetails;
	}

	public BikeAdditionalDetailsDTO getAdditionalDetails() {
		return additionalDetails;
	}

	public void setAdditionalDetails(BikeAdditionalDetailsDTO additionalDetails) {
		this.additionalDetails = additionalDetails;
	}

}

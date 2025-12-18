package com.insurance.twoWheelerInc_service.dto;

public class BikeLocationDetailsDTO {

	private String city;
	private String state;
	private String pincode;
	private Boolean isFloodProneArea;
	private Boolean isHighTheftArea;
	private String parkingType;

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public Boolean getIsFloodProneArea() {
		return isFloodProneArea;
	}

	public void setIsFloodProneArea(Boolean isFloodProneArea) {
		this.isFloodProneArea = isFloodProneArea;
	}

	public Boolean getIsHighTheftArea() {
		return isHighTheftArea;
	}

	public void setIsHighTheftArea(Boolean isHighTheftArea) {
		this.isHighTheftArea = isHighTheftArea;
	}

	public String getParkingType() {
		return parkingType;
	}

	public void setParkingType(String parkingType) {
		this.parkingType = parkingType;
	}

}

package com.insurance.twoWheelerInc_service.dto;

public class BikeDetailsDTO {
	private String make;
	private String model;
	private String variant;
	private Integer yearOfManufacture;
	private String fuelType; // PETROL / ELECTRIC / CNG / DIESEL
	private Integer engineCapacityCC;
	private Double motorPowerKW;
	private String vehicleType; // SCOOTER / MOTORBIKE / SPORTS
	private Boolean isNewVehicle;

	public String getMake() {
		return make;
	}

	public void setMake(String make) {
		this.make = make;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getVariant() {
		return variant;
	}

	public void setVariant(String variant) {
		this.variant = variant;
	}

	public Integer getYearOfManufacture() {
		return yearOfManufacture;
	}

	public void setYearOfManufacture(Integer yearOfManufacture) {
		this.yearOfManufacture = yearOfManufacture;
	}

	public String getFuelType() {
		return fuelType;
	}

	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}

	public Integer getEngineCapacityCC() {
		return engineCapacityCC;
	}

	public void setEngineCapacityCC(Integer engineCapacityCC) {
		this.engineCapacityCC = engineCapacityCC;
	}

	public Double getMotorPowerKW() {
		return motorPowerKW;
	}

	public void setMotorPowerKW(Double motorPowerKW) {
		this.motorPowerKW = motorPowerKW;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public Boolean getIsNewVehicle() {
		return isNewVehicle;
	}

	public void setIsNewVehicle(Boolean isNewVehicle) {
		this.isNewVehicle = isNewVehicle;
	}
}
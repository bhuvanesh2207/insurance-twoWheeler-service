package com.insurance.twoWheelerInc_service.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "ai_insurance_recommendation")
public class AIInsuranceRecommendation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;

	private String insuranceType; // HEALTH / BIKE / CAR

	private String provider; // OPENAI / INTERNAL

	@Column(columnDefinition = "json")
	private String aiResponseJson;

	private String aiVersion;

	private LocalDateTime createdAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getAiResponseJson() {
		return aiResponseJson;
	}

	public void setAiResponseJson(String aiResponseJson) {
		this.aiResponseJson = aiResponseJson;
	}

	public String getAiVersion() {
		return aiVersion;
	}

	public void setAiVersion(String aiVersion) {
		this.aiVersion = aiVersion;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}

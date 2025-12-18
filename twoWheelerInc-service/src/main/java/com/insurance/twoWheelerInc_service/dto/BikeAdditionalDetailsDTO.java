package com.insurance.twoWheelerInc_service.dto;

public class BikeAdditionalDetailsDTO {

	// Rider / Ownership
	private Integer riderAge;
	private Boolean hasValidLicense;
	private Integer ridingExperienceYears;
	private Integer previousClaimsCount;
	private String existingNCB; // 0%, 20%, 25%, etc.
	private Boolean isOwnerRider;

	// Previous Policy
	private String previousPolicyNumber;
	private String previousInsurer;
	private String policyExpiryDate; // yyyy-MM-dd

	// Usage
	private String usageFrequency; // LOW / MEDIUM / HIGH
	private Integer avgDailyDistanceKm;
	private Boolean usedForCommercial;
	private Boolean frequentHighwayUsage;

	// IDV
	private Double preferredIDV;
	private String idvPreference; // LOW / MEDIUM / HIGH

	// Add-ons
	private Boolean zeroDepreciation;
	private Boolean engineProtect;
	private Boolean returnToInvoice;
	private Boolean roadsideAssistance;
	private Boolean consumablesCover;
	private Boolean ncbProtection;
	private Boolean pillionPACover;
	private Boolean helmetCover;
	private Boolean keyLockReplacement;
	private Boolean tyreRimProtection;
	private Boolean accessoriesCover;
	private Double accessoriesValue;

	// Financial / Preferences
	private String policyType; // TP / COMPREHENSIVE
	private Integer policyTerm; // 1 or more years
	private Double voluntaryDeductible;
	private String priority; // LOW_PREMIUM / BALANCED / MAX_COVER
	private Integer annualBudget;

	public Integer getRiderAge() {
		return riderAge;
	}

	public void setRiderAge(Integer riderAge) {
		this.riderAge = riderAge;
	}

	public Boolean getHasValidLicense() {
		return hasValidLicense;
	}

	public void setHasValidLicense(Boolean hasValidLicense) {
		this.hasValidLicense = hasValidLicense;
	}

	public Integer getRidingExperienceYears() {
		return ridingExperienceYears;
	}

	public void setRidingExperienceYears(Integer ridingExperienceYears) {
		this.ridingExperienceYears = ridingExperienceYears;
	}

	public Integer getPreviousClaimsCount() {
		return previousClaimsCount;
	}

	public void setPreviousClaimsCount(Integer previousClaimsCount) {
		this.previousClaimsCount = previousClaimsCount;
	}

	public String getExistingNCB() {
		return existingNCB;
	}

	public void setExistingNCB(String existingNCB) {
		this.existingNCB = existingNCB;
	}

	public Boolean getIsOwnerRider() {
		return isOwnerRider;
	}

	public void setIsOwnerRider(Boolean isOwnerRider) {
		this.isOwnerRider = isOwnerRider;
	}

	public String getPreviousPolicyNumber() {
		return previousPolicyNumber;
	}

	public void setPreviousPolicyNumber(String previousPolicyNumber) {
		this.previousPolicyNumber = previousPolicyNumber;
	}

	public String getPreviousInsurer() {
		return previousInsurer;
	}

	public void setPreviousInsurer(String previousInsurer) {
		this.previousInsurer = previousInsurer;
	}

	public String getPolicyExpiryDate() {
		return policyExpiryDate;
	}

	public void setPolicyExpiryDate(String policyExpiryDate) {
		this.policyExpiryDate = policyExpiryDate;
	}

	public String getUsageFrequency() {
		return usageFrequency;
	}

	public void setUsageFrequency(String usageFrequency) {
		this.usageFrequency = usageFrequency;
	}

	public Integer getAvgDailyDistanceKm() {
		return avgDailyDistanceKm;
	}

	public void setAvgDailyDistanceKm(Integer avgDailyDistanceKm) {
		this.avgDailyDistanceKm = avgDailyDistanceKm;
	}

	public Boolean getUsedForCommercial() {
		return usedForCommercial;
	}

	public void setUsedForCommercial(Boolean usedForCommercial) {
		this.usedForCommercial = usedForCommercial;
	}

	public Boolean getFrequentHighwayUsage() {
		return frequentHighwayUsage;
	}

	public void setFrequentHighwayUsage(Boolean frequentHighwayUsage) {
		this.frequentHighwayUsage = frequentHighwayUsage;
	}

	public Double getPreferredIDV() {
		return preferredIDV;
	}

	public void setPreferredIDV(Double preferredIDV) {
		this.preferredIDV = preferredIDV;
	}

	public String getIdvPreference() {
		return idvPreference;
	}

	public void setIdvPreference(String idvPreference) {
		this.idvPreference = idvPreference;
	}

	public Boolean getZeroDepreciation() {
		return zeroDepreciation;
	}

	public void setZeroDepreciation(Boolean zeroDepreciation) {
		this.zeroDepreciation = zeroDepreciation;
	}

	public Boolean getEngineProtect() {
		return engineProtect;
	}

	public void setEngineProtect(Boolean engineProtect) {
		this.engineProtect = engineProtect;
	}

	public Boolean getReturnToInvoice() {
		return returnToInvoice;
	}

	public void setReturnToInvoice(Boolean returnToInvoice) {
		this.returnToInvoice = returnToInvoice;
	}

	public Boolean getRoadsideAssistance() {
		return roadsideAssistance;
	}

	public void setRoadsideAssistance(Boolean roadsideAssistance) {
		this.roadsideAssistance = roadsideAssistance;
	}

	public Boolean getConsumablesCover() {
		return consumablesCover;
	}

	public void setConsumablesCover(Boolean consumablesCover) {
		this.consumablesCover = consumablesCover;
	}

	public Boolean getNcbProtection() {
		return ncbProtection;
	}

	public void setNcbProtection(Boolean ncbProtection) {
		this.ncbProtection = ncbProtection;
	}

	public Boolean getPillionPACover() {
		return pillionPACover;
	}

	public void setPillionPACover(Boolean pillionPACover) {
		this.pillionPACover = pillionPACover;
	}

	public Boolean getHelmetCover() {
		return helmetCover;
	}

	public void setHelmetCover(Boolean helmetCover) {
		this.helmetCover = helmetCover;
	}

	public Boolean getKeyLockReplacement() {
		return keyLockReplacement;
	}

	public void setKeyLockReplacement(Boolean keyLockReplacement) {
		this.keyLockReplacement = keyLockReplacement;
	}

	public Boolean getTyreRimProtection() {
		return tyreRimProtection;
	}

	public void setTyreRimProtection(Boolean tyreRimProtection) {
		this.tyreRimProtection = tyreRimProtection;
	}

	public Boolean getAccessoriesCover() {
		return accessoriesCover;
	}

	public void setAccessoriesCover(Boolean accessoriesCover) {
		this.accessoriesCover = accessoriesCover;
	}

	public Double getAccessoriesValue() {
		return accessoriesValue;
	}

	public void setAccessoriesValue(Double accessoriesValue) {
		this.accessoriesValue = accessoriesValue;
	}

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public Integer getPolicyTerm() {
		return policyTerm;
	}

	public void setPolicyTerm(Integer policyTerm) {
		this.policyTerm = policyTerm;
	}

	public Double getVoluntaryDeductible() {
		return voluntaryDeductible;
	}

	public void setVoluntaryDeductible(Double voluntaryDeductible) {
		this.voluntaryDeductible = voluntaryDeductible;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Integer getAnnualBudget() {
		return annualBudget;
	}

	public void setAnnualBudget(Integer annualBudget) {
		this.annualBudget = annualBudget;
	}

}
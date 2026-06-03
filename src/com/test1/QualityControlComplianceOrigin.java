package com.test1;

public class QualityControlComplianceOrigin {
	private Integer qualityControlComplianceCode;
	private Integer dataCustodianId;
	private Integer exemptCodeId;
	private String ExcemptionAppicable;
	private Integer businessIndicator;
	private boolean userCode;
	private boolean countryCode;
	private String unitName;
	private String custodialAccountMappingId;
	private String creationCr;
	private String modifiedCr;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public QualityControlComplianceOrigin() {

	}

	public QualityControlComplianceOrigin(Integer qualityControlComplianceCode, Integer dataCustodianId,
			Integer exemptCodeId, String excemptionAppicable, Integer businessIndicator, boolean userCode,
			boolean countryCode, String unitName, String custodialAccountMappingId, String creationCr,
			String modifiedCr, String creationDate, String modifiedDate, String entityState) {
		super();
		this.qualityControlComplianceCode = qualityControlComplianceCode;
		this.dataCustodianId = dataCustodianId;
		this.exemptCodeId = exemptCodeId;
		ExcemptionAppicable = excemptionAppicable;
		this.businessIndicator = businessIndicator;
		this.userCode = userCode;
		this.countryCode = countryCode;
		this.unitName = unitName;
		this.custodialAccountMappingId = custodialAccountMappingId;
		this.creationCr = creationCr;
		this.modifiedCr = modifiedCr;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getQualityControlComplianceCode() {
		return qualityControlComplianceCode;
	}

	public void setQualityControlComplianceCode(Integer qualityControlComplianceCode) {
		this.qualityControlComplianceCode = qualityControlComplianceCode;
	}

	public Integer getDataCustodianId() {
		return dataCustodianId;
	}

	public void setDataCustodianId(Integer dataCustodianId) {
		this.dataCustodianId = dataCustodianId;
	}

	public Integer getExemptCodeId() {
		return exemptCodeId;
	}

	public void setExemptCodeId(Integer exemptCodeId) {
		this.exemptCodeId = exemptCodeId;
	}

	public String getExcemptionAppicable() {
		return ExcemptionAppicable;
	}

	public void setExcemptionAppicable(String excemptionAppicable) {
		ExcemptionAppicable = excemptionAppicable;
	}

	public Integer getBusinessIndicator() {
		return businessIndicator;
	}

	public void setBusinessIndicator(Integer businessIndicator) {
		this.businessIndicator = businessIndicator;
	}

	public boolean isUserCode() {
		return userCode;
	}

	public void setUserCode(boolean userCode) {
		this.userCode = userCode;
	}

	public boolean isCountryCode() {
		return countryCode;
	}

	public void setCountryCode(boolean countryCode) {
		this.countryCode = countryCode;
	}

	public String getUnitName() {
		return unitName;
	}

	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}

	public String getCustodialAccountMappingId() {
		return custodialAccountMappingId;
	}

	public void setCustodialAccountMappingId(String custodialAccountMappingId) {
		this.custodialAccountMappingId = custodialAccountMappingId;
	}

	public String getCreationCr() {
		return creationCr;
	}

	public void setCreationCr(String creationCr) {
		this.creationCr = creationCr;
	}

	public String getModifiedCr() {
		return modifiedCr;
	}

	public void setModifiedCr(String modifiedCr) {
		this.modifiedCr = modifiedCr;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}

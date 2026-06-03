package com.test1;

public class QualityControlCompliance {
	private Integer qualityControlComplianceCode;
	private Integer custodialAccountEffective;
	private String custodialAccountEffectiveDate;
	private String custodialAccountqualityControlComplianceDesc;
	private String custodialAccountqualityControlComplianceShortDesc;
	private Integer custodialAccountDecimalPositions;
	private String custodialAccountqualityControlComplianceSymbol;
	private String custodialAccountqualityControlComplianceScale;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public QualityControlCompliance() {

	}

	public QualityControlCompliance(Integer qualityControlComplianceCode, Integer custodialAccountEffective,
			String custodialAccountEffectiveDate, String custodialAccountqualityControlComplianceDesc,
			String custodialAccountqualityControlComplianceShortDesc, Integer custodialAccountDecimalPositions,
			String custodialAccountqualityControlComplianceSymbol, String custodialAccountqualityControlComplianceScale,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.qualityControlComplianceCode = qualityControlComplianceCode;
		this.custodialAccountEffective = custodialAccountEffective;
		this.custodialAccountEffectiveDate = custodialAccountEffectiveDate;
		this.custodialAccountqualityControlComplianceDesc = custodialAccountqualityControlComplianceDesc;
		this.custodialAccountqualityControlComplianceShortDesc = custodialAccountqualityControlComplianceShortDesc;
		this.custodialAccountDecimalPositions = custodialAccountDecimalPositions;
		this.custodialAccountqualityControlComplianceSymbol = custodialAccountqualityControlComplianceSymbol;
		this.custodialAccountqualityControlComplianceScale = custodialAccountqualityControlComplianceScale;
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

	public Integer getCustodialAccountEffective() {
		return custodialAccountEffective;
	}

	public void setCustodialAccountEffective(Integer custodialAccountEffective) {
		this.custodialAccountEffective = custodialAccountEffective;
	}

	public String getCustodialAccountEffectiveDate() {
		return custodialAccountEffectiveDate;
	}

	public void setCustodialAccountEffectiveDate(String custodialAccountEffectiveDate) {
		this.custodialAccountEffectiveDate = custodialAccountEffectiveDate;
	}

	public String getCustodialAccountqualityControlComplianceDesc() {
		return custodialAccountqualityControlComplianceDesc;
	}

	public void setCustodialAccountqualityControlComplianceDesc(String custodialAccountqualityControlComplianceDesc) {
		this.custodialAccountqualityControlComplianceDesc = custodialAccountqualityControlComplianceDesc;
	}

	public String getCustodialAccountqualityControlComplianceShortDesc() {
		return custodialAccountqualityControlComplianceShortDesc;
	}

	public void setCustodialAccountqualityControlComplianceShortDesc(
			String custodialAccountqualityControlComplianceShortDesc) {
		this.custodialAccountqualityControlComplianceShortDesc = custodialAccountqualityControlComplianceShortDesc;
	}

	public Integer getCustodialAccountDecimalPositions() {
		return custodialAccountDecimalPositions;
	}

	public void setCustodialAccountDecimalPositions(Integer custodialAccountDecimalPositions) {
		this.custodialAccountDecimalPositions = custodialAccountDecimalPositions;
	}

	public String getCustodialAccountqualityControlComplianceSymbol() {
		return custodialAccountqualityControlComplianceSymbol;
	}

	public void setCustodialAccountqualityControlComplianceSymbol(
			String custodialAccountqualityControlComplianceSymbol) {
		this.custodialAccountqualityControlComplianceSymbol = custodialAccountqualityControlComplianceSymbol;
	}

	public String getCustodialAccountqualityControlComplianceScale() {
		return custodialAccountqualityControlComplianceScale;
	}

	public void setCustodialAccountqualityControlComplianceScale(String custodialAccountqualityControlComplianceScale) {
		this.custodialAccountqualityControlComplianceScale = custodialAccountqualityControlComplianceScale;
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

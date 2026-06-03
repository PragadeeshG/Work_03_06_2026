create table if not exists quality_control_compliance(
quality_control_compliance_code Integer not null,
custodial_account_effective Integer null,
custodial_account_effective_date varchar(255) null,
custodial_accountquality_control_compliance_desc varchar(255) null,
custodial_accountquality_control_compliance_short_desc varchar(255) null,
custodial_account_decimal_positions Integer null,
custodial_accountquality_control_compliance_symbol varchar(255) null,
custodial_accountquality_control_compliance_scale varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint quality_control_compliance_pk primary key(quality_control_compliance_code));

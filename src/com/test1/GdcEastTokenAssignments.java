package com.test1;

public class GdcEastTokenAssignments {
	private String eastTokenAssignments;
	private String ignoredKeywords;
	private String declaration;
	private String skipWhitespace;
	private String datatypeDeclaration;
	private Integer datatypeData;
	private String skipArrayDimensions;
	private Integer skipPatterns;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public GdcEastTokenAssignments() {

	}

	public GdcEastTokenAssignments(String eastTokenAssignments, String ignoredKeywords, String declaration,
			String skipWhitespace, String datatypeDeclaration, Integer datatypeData, String skipArrayDimensions,
			Integer skipPatterns, String creationDate, String modifiedDate, String entityState) {
		super();
		this.eastTokenAssignments = eastTokenAssignments;
		this.ignoredKeywords = ignoredKeywords;
		this.declaration = declaration;
		this.skipWhitespace = skipWhitespace;
		this.datatypeDeclaration = datatypeDeclaration;
		this.datatypeData = datatypeData;
		this.skipArrayDimensions = skipArrayDimensions;
		this.skipPatterns = skipPatterns;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public String getEastTokenAssignments() {
		return eastTokenAssignments;
	}

	public void setEastTokenAssignments(String eastTokenAssignments) {
		this.eastTokenAssignments = eastTokenAssignments;
	}

	public String getIgnoredKeywords() {
		return ignoredKeywords;
	}

	public void setIgnoredKeywords(String ignoredKeywords) {
		this.ignoredKeywords = ignoredKeywords;
	}

	public String getDeclaration() {
		return declaration;
	}

	public void setDeclaration(String declaration) {
		this.declaration = declaration;
	}

	public String getSkipWhitespace() {
		return skipWhitespace;
	}

	public void setSkipWhitespace(String skipWhitespace) {
		this.skipWhitespace = skipWhitespace;
	}

	public String getDatatypeDeclaration() {
		return datatypeDeclaration;
	}

	public void setDatatypeDeclaration(String datatypeDeclaration) {
		this.datatypeDeclaration = datatypeDeclaration;
	}

	public Integer getDatatypeData() {
		return datatypeData;
	}

	public void setDatatypeData(Integer datatypeData) {
		this.datatypeData = datatypeData;
	}

	public String getSkipArrayDimensions() {
		return skipArrayDimensions;
	}

	public void setSkipArrayDimensions(String skipArrayDimensions) {
		this.skipArrayDimensions = skipArrayDimensions;
	}

	public Integer getSkipPatterns() {
		return skipPatterns;
	}

	public void setSkipPatterns(Integer skipPatterns) {
		this.skipPatterns = skipPatterns;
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

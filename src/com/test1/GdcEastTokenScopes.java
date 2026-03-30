package com.test1;

public class GdcEastTokenScopes {
	private Integer eastTokenScopeCode;
	private String tokenLen;
	private String tokenDepth;
	private boolean stackPush;
	private String stackSplice;
	private boolean skipArrayArguments;
	private String hasWhitespace;
	private Integer identType;
	private String preprocessor;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public GdcEastTokenScopes() {

	}

	public GdcEastTokenScopes(Integer eastTokenScopeCode, String tokenLen, String tokenDepth, boolean stackPush,
			String stackSplice, boolean skipArrayArguments, String hasWhitespace, Integer identType,
			String preprocessor, String creationDate, String modifiedDate, String entityState) {
		super();
		this.eastTokenScopeCode = eastTokenScopeCode;
		this.tokenLen = tokenLen;
		this.tokenDepth = tokenDepth;
		this.stackPush = stackPush;
		this.stackSplice = stackSplice;
		this.skipArrayArguments = skipArrayArguments;
		this.hasWhitespace = hasWhitespace;
		this.identType = identType;
		this.preprocessor = preprocessor;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getEastTokenScopeCode() {
		return eastTokenScopeCode;
	}

	public void setEastTokenScopeCode(Integer eastTokenScopeCode) {
		this.eastTokenScopeCode = eastTokenScopeCode;
	}

	public String getTokenLen() {
		return tokenLen;
	}

	public void setTokenLen(String tokenLen) {
		this.tokenLen = tokenLen;
	}

	public String getTokenDepth() {
		return tokenDepth;
	}

	public void setTokenDepth(String tokenDepth) {
		this.tokenDepth = tokenDepth;
	}

	public boolean isStackPush() {
		return stackPush;
	}

	public void setStackPush(boolean stackPush) {
		this.stackPush = stackPush;
	}

	public String getStackSplice() {
		return stackSplice;
	}

	public void setStackSplice(String stackSplice) {
		this.stackSplice = stackSplice;
	}

	public boolean isSkipArrayArguments() {
		return skipArrayArguments;
	}

	public void setSkipArrayArguments(boolean skipArrayArguments) {
		this.skipArrayArguments = skipArrayArguments;
	}

	public String getHasWhitespace() {
		return hasWhitespace;
	}

	public void setHasWhitespace(String hasWhitespace) {
		this.hasWhitespace = hasWhitespace;
	}

	public Integer getIdentType() {
		return identType;
	}

	public void setIdentType(Integer identType) {
		this.identType = identType;
	}

	public String getPreprocessor() {
		return preprocessor;
	}

	public void setPreprocessor(String preprocessor) {
		this.preprocessor = preprocessor;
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

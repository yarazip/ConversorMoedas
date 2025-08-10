package com.conversor;

import java.util.Map;

import com.google.gson.annotations.SerializedName;

public class CurrencyResponse {
	private String result;

	@SerializedName("base_code")
	private String baseCode;

	@SerializedName("conversion_rates")
	private Map<String, Double> conversionRates;

	public String getResult() {
		return result;
	}

	public String getBaseCode() {
		return baseCode;
	}

	public Map<String, Double> getConversionRates() {
		return conversionRates;
	}
}

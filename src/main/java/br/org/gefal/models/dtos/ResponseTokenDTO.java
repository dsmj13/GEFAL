package br.org.gefal.models.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ResponseTokenDTO(
	    @JsonProperty("access_token") String accessToken,
	    @JsonProperty("refresh_token") String refreshToken,
	    @JsonProperty("expire_in") Integer expireIn
	) {}
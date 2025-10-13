package com.plsplay.plsplayauth.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
		@NotBlank String mobilePhone,
		@NotBlank String password
) {}



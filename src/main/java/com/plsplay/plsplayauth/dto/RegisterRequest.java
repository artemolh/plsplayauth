package com.plsplay.plsplayauth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
		@NotBlank
		@Pattern(regexp = "^\\+998\\s\\d{2}\\s\\d{3}\\s\\d{2}\\s\\d{2}$")
		String mobilePhone,

		@NotBlank
		@Size(min = 6)
		@Pattern(regexp = ".*[A-Z].*", message = "Пароль должен содержать хотя бы одну заглавную букву")
		String password,

		@NotBlank
		String confirmPassword
) {}



package com.plsplay.plsplayauth.dto;

import java.util.UUID;

public record UserRecord(
	Long id,
	UUID uuid,
	String email,
	String mobilePhone,
	String passwordHash,
	String role,
	boolean mustChangePassword,
	boolean deleted
) {}

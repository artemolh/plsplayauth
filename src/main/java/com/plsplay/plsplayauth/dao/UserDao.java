package com.plsplay.plsplayauth.dao;

import com.plsplay.plsplayauth.dto.UserRecord;

import java.util.Optional;
import java.util.UUID;

public interface UserDao {


	Optional<UserRecord> findByMobilePhone(String mobilePhone);
	Optional<UserRecord> findById(Long id);
	Optional<UserRecord> findByUuid(UUID uuid);

	boolean existsByMobilePhone(String mobilePhone);
	Long insertUser(String emailNullable, String mobilePhone, String passwordHash, String role);
}



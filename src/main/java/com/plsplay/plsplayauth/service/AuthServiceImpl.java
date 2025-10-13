package com.plsplay.plsplayauth.service;

import com.plsplay.plsplayauth.dao.UserDao;
import com.plsplay.plsplayauth.dto.LoginRequest;
import com.plsplay.plsplayauth.dto.TokenResponse;
import com.plsplay.plsplayauth.dto.RegisterRequest;
import com.plsplay.plsplayauth.dto.UserRecord;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

	private final UserDao userDao;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;

	public AuthServiceImpl(UserDao userDao, PasswordEncoder passwordEncoder, JwtService jwtService) {
		this.userDao = userDao;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
	}

	@Override
	public TokenResponse login(LoginRequest request) {
		Optional<UserRecord> userOpt = userDao.findByMobilePhone(request.mobilePhone());
		if (userOpt.isEmpty()) {
			throw new RuntimeException("Unauthorized");
		}
		var user = userOpt.get();
		if (!passwordEncoder.matches(request.password(), user.passwordHash())) {
			throw new RuntimeException("Unauthorized");
		}
		String access = jwtService.generateAccessToken(user.id(), user.uuid().toString(), user.mobilePhone(), user.role());
		String refresh = jwtService.generateRefreshToken(user.id(), user.uuid().toString());
		return new TokenResponse(access, refresh);
	}

	@Override
	public TokenResponse refresh(String refreshToken) {
		var claims = jwtService.parseAndValidate(refreshToken);
		String type = (String) claims.get("type");
		if (!"refresh".equals(type)) {
			throw new RuntimeException("Unauthorized");
		}
		Long userId = claims.get("user_id", Number.class).longValue();
		var userOpt = userDao.findById(userId);
		if (userOpt.isEmpty()) {
			throw new RuntimeException("Unauthorized");
		}
		var user = userOpt.get();
		String newAccess = jwtService.generateAccessToken(user.id(), user.uuid().toString(), user.mobilePhone(), user.role());
		String newRefresh = jwtService.generateRefreshToken(user.id(), user.uuid().toString());
		return new TokenResponse(newAccess, newRefresh);
	}

	@Override
	public void register(RegisterRequest request) {
		if (!request.password().equals(request.confirmPassword())) {
			throw new RuntimeException("Пароли не совпадают");
		}
		if (userDao.existsByMobilePhone(request.mobilePhone())) {
			throw new RuntimeException("Пользователь с таким номером уже существует");
		}
		String hash = passwordEncoder.encode(request.password());
		userDao.insertUser(null, request.mobilePhone(), hash, "USER");
	}
}



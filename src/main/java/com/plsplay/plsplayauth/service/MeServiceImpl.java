package com.plsplay.plsplayauth.service;

import com.plsplay.plsplayauth.dao.UserDao;
import com.plsplay.plsplayauth.dto.MeResponse;
import org.springframework.stereotype.Service;

@Service
public class MeServiceImpl implements MeService {

	private final UserDao userDao;

	public MeServiceImpl(UserDao userDao) {
		this.userDao = userDao;
	}

	@Override
	public MeResponse getMe(Long userId) {
		var user = userDao.findById(userId).orElseThrow(() -> new RuntimeException("Not Found"));
		return new MeResponse(user.uuid().toString(), user.mobilePhone(), user.role());
	}
}



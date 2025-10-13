package com.plsplay.plsplayauth.service;

import com.plsplay.plsplayauth.dto.MeResponse;

public interface MeService {
	MeResponse getMe(Long userId);
}



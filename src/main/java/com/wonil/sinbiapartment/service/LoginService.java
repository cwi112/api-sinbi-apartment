package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.configure.JwtTokenProvider;
import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.enums.ResidentGroup;
import com.wonil.sinbiapartment.exception.*;
import com.wonil.sinbiapartment.model.resident.LoginRequest;
import com.wonil.sinbiapartment.model.resident.LoginResponse;
import com.wonil.sinbiapartment.model.resident.LoginSecurityResponse;
import com.wonil.sinbiapartment.repository.ResidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoginService {
    private final ResidentRepository residentRepository;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    // 로그인 타입은 WEB or APP (WEB인경우 토큰 유효시간 10시간, APP은 1년)
    public LoginSecurityResponse doLogin(ResidentGroup residentGroup, LoginRequest loginRequest, String loginType) {
        Resident resident = residentRepository.findByUsername(loginRequest.getUsername()).orElseThrow(CMissingDataException::new); // 회원정보가 없습니다 던지기

        if (!resident.getIsEnable()) throw new CMissingDataException(); // 회원탈퇴인 경우인데 DB에 남아있으므로 이걸 안 들키려면 회원정보가 없습니다 이걸로 던져야 함.
        if (!resident.getResidentGroup().equals(residentGroup)) throw new CMissingDataException(); // 일반회원이 최고관리자용으로 로그인하려거나 이런 경우이므로 메세지는 회원정보가 없습니다로 일단 던짐.
        if (!passwordEncoder.matches(loginRequest.getPassword(), resident.getPassword())) throw new CMissingDataException(); // 비밀번호가 일치하지 않습니다 던짐

        String token = jwtTokenProvider.createToken(String.valueOf(resident.getUsername()), resident.getResidentGroup().toString(), loginType);

        return new LoginSecurityResponse.LoginSecurityResponseBuilder(token, resident.getName()).build();
    }
    public LoginResponse doResidentLogin(LoginRequest request) {
        Resident resident = residentRepository.findByUsername(request.getUsername()).orElseThrow(CMissingDataException::new);

        if (!resident.getIsEnable()) throw new CCheckEnableException();
        if (!resident.getUsername().equals(request.getUsername())) throw new CDoesNotMatchAccountException();
        if (!resident.getPassword().equals(request.getPassword())) throw new CDoesNotMatchPasswordException();
        //if (resident.getIsAdmin()) throw new CCheckAdminException();

        return new LoginResponse.LoginResponseBuilder(resident).build();
    }
}

package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.exception.*;
import com.wonil.sinbiapartment.model.resident.LoginRequest;
import com.wonil.sinbiapartment.model.resident.LoginResponse;
import com.wonil.sinbiapartment.repository.ResidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class LoginService {
    private final ResidentRepository residentRepository;

//    public LoginResponse doResidentLogin(LoginRequest request) {
//        //Resident resident = residentRepository.findByUsernameAndIsAdminFalse(request.getUsername()).orElseThrow(CMissingDataException::new);
//
//        if (!resident.getIsEnable()) throw new CCheckEnableException();
//        if (!resident.getUsername().equals(request.getUsername())) throw new CDoesNotMatchAccountException();
//        if (!resident.getPassword().equals(request.getPassword())) throw new CDoesNotMatchPasswordException();
//        if (resident.getIsAdmin()) throw new CCheckAdminException();
//
//        return new LoginResponse.LoginResponseBuilder(resident).build();
//    }
}

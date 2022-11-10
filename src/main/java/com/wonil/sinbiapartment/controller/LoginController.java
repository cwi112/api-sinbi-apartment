package com.wonil.sinbiapartment.controller;

import com.wonil.sinbiapartment.model.SingleResult;
import com.wonil.sinbiapartment.model.resident.LoginRequest;
import com.wonil.sinbiapartment.model.resident.LoginResponse;
import com.wonil.sinbiapartment.service.LoginService;
import com.wonil.sinbiapartment.service.ResponseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Api(tags = "로그인 처리")
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/login")
public class LoginController {
    private final LoginService loginService;

//    @ApiOperation(value = "입주민 로그인")
//    @PostMapping("/resident")
//    public SingleResult<LoginResponse> doResidentLogin(@RequestBody @Valid LoginRequest request) {
//        return ResponseService.getSingleResult(loginService.doResidentLogin(request));
//    }
}

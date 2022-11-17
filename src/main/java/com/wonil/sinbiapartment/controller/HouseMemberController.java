package com.wonil.sinbiapartment.controller;

import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.model.CommonResult;
import com.wonil.sinbiapartment.model.ListResult;
import com.wonil.sinbiapartment.model.SingleResult;
import com.wonil.sinbiapartment.model.housemember.FamilyDetailItem;
import com.wonil.sinbiapartment.model.housemember.HouseMemberRequest;
import com.wonil.sinbiapartment.service.HouseMemberService;
import com.wonil.sinbiapartment.service.ResidentService;
import com.wonil.sinbiapartment.service.ResponseService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Api(tags = "세대원 관리")
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/house-member")
public class HouseMemberController {
    private final HouseMemberService houseMemberService;
    private final ResidentService residentService;

    @ApiImplicitParams({
            @ApiImplicitParam(name = "residentId", value = "회원 등록번호", required = true)
    })
    @ApiOperation(value = "세대원 등록")
    @PostMapping("/new/{residentId}")
    public CommonResult setHouseMember(@PathVariable long residentId, @RequestBody @Valid HouseMemberRequest request) {
        Resident resident = residentService.getResident(residentId);
        houseMemberService.setHouseMember(resident, request);

        return ResponseService.getSuccessResult();
    }

    @ApiImplicitParams({
            @ApiImplicitParam(name = "residentId", value = "회원 등록번호", required = true)
    })
    @ApiOperation(value = "가족 구성원 이름 가져오기")
    @GetMapping("/family-detail/{residentId}")
    public ListResult<FamilyDetailItem> getFamilyDetail(@PathVariable long residentId) {
        return ResponseService.getListResult(houseMemberService.getFamilyDetail(residentId), true);
    }
}

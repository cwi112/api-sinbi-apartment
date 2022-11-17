package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.HouseMember;
import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.model.ListResult;
import com.wonil.sinbiapartment.model.housemember.FamilyDetailItem;
import com.wonil.sinbiapartment.model.housemember.HouseMemberRequest;
import com.wonil.sinbiapartment.repository.HouseMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.LinkedList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class HouseMemberService {
    private final HouseMemberRepository houseMemberRepository;

    /**
     * 세대주의 세대원 등록하기
     *
     * @param resident 세대주 시퀀스
     * @param request 세대원 등록 Model
     */
    public void setHouseMember(Resident resident, HouseMemberRequest request) {
        HouseMember houseMember = new HouseMember.HouseMemberBuilder(resident, request).build();
        houseMemberRepository.save(houseMember);
    }

    public ListResult<FamilyDetailItem> getFamilyDetail(long residentId) {
        List<HouseMember> houseMembers = houseMemberRepository.findAllByResident_Id(residentId);
        List<FamilyDetailItem> result = new LinkedList<>();

        houseMembers.forEach(houseMember -> {
            FamilyDetailItem familyDetailItem = new FamilyDetailItem.FamilyDetailItemBuilder(houseMember).build();
            result.add(familyDetailItem);
        });
        return ListConvertService.settingResult(result);
    }
}

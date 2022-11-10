package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.HouseMember;
import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.model.housemember.HouseMemberRequest;
import com.wonil.sinbiapartment.repository.HouseMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
}

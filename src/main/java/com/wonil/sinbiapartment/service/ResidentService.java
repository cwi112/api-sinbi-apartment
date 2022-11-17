package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.enums.ResidentGroup;
import com.wonil.sinbiapartment.exception.CCheckResidentException;
import com.wonil.sinbiapartment.exception.CMissingDataException;
import com.wonil.sinbiapartment.model.resident.MyInfoItem;
import com.wonil.sinbiapartment.model.resident.ResidentRequest;
import com.wonil.sinbiapartment.repository.ResidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ResidentService {
    private final ResidentRepository residentRepository;

    /**
     * 해당 시퀀스 Record 반환
     *
     * @param residentId 회원 시퀀스
     * @return Resident Record
     */
    public Resident getResident(long residentId) {
        return residentRepository.findById(residentId).orElseThrow(CCheckResidentException::new);
    }

//    /**
//     * 관리자가 입주민 정보 등록하기
//     *
//     * @param request 회원 등록 Model
//     */
//    public void setResident(ResidentRequest request) {
//        Resident resident = new Resident.ResidentBuilder(request).build();
//        residentRepository.save(resident);
//    }

    public MyInfoItem getMyInfo(long residentId) {
        Resident resident = residentRepository.findById(residentId).orElseThrow(CMissingDataException::new);
        return new MyInfoItem.MyInfoItemBuilder(resident).build();
    }

    /**
     * 권한 변경
     *
     * @param residentId 회원 시퀀스
     * @param residentGroup 입주민 or 관리자 권한
     */
    public void putResidentAdmin(long residentId, ResidentGroup residentGroup) {
        Resident resident = residentRepository.findById(residentId).orElseThrow(CCheckResidentException::new);
        resident.putResidentRight(residentGroup);
        residentRepository.save(resident);
    }


}

package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.exception.CCheckResidentException;
import com.wonil.sinbiapartment.exception.CMissingDataException;
import com.wonil.sinbiapartment.exception.CUsernameSignInFailedException;
import com.wonil.sinbiapartment.model.resident.ResidentRequest;
import com.wonil.sinbiapartment.repository.ResidentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AccountStatusUserDetailsChecker;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ResidentService implements UserDetailsService {
    private final ResidentRepository residentRepository;
    private final AccountStatusUserDetailsChecker detailsChecker = new AccountStatusUserDetailsChecker();

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Resident resident = residentRepository.findByUsername(username).orElseThrow(CUsernameSignInFailedException::new);
        detailsChecker.check(resident);
        return resident;
    }
    /**
     * 해당 시퀀스 Record 반환
     *
     * @param residentId 회원 시퀀스
     * @return Resident Record
     */
    public Resident getResident(long residentId) {
        return residentRepository.findById(residentId).orElseThrow(CCheckResidentException::new);
    }

    /**
     * 관리자가 입주민 정보 등록하기
     *
     * @param request 회원 등록 Model
     */
    public void setResident(ResidentRequest request) {
        Resident resident = new Resident.ResidentBuilder(request).build();
        residentRepository.save(resident);
    }

    /**
     * 권한 변경
     *
     * @param residentId 회원 시퀀스
     * @param isAdmin 입주민 or 관리자 권한
     */
//    public void putResidentAdmin(long residentId, boolean isAdmin) {
//        Resident resident = residentRepository.findById(residentId).orElseThrow(CCheckResidentException::new);
//        resident.putResidentAdmin(isAdmin);
//        residentRepository.save(resident);
//    }


}

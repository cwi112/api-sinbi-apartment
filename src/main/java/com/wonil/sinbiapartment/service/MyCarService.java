package com.wonil.sinbiapartment.service;

import com.wonil.sinbiapartment.entity.MyCar;
import com.wonil.sinbiapartment.entity.Resident;
import com.wonil.sinbiapartment.model.mycar.MyCarRequest;
import com.wonil.sinbiapartment.repository.MyCarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MyCarService {
    private final MyCarRepository myCarRepository;

    /**
     * 세대주의 차량 등록하기
     *
     * @param resident 세대주 시퀀스
     * @param request 차량 등록 Model
     */
    public void setMyCar(Resident resident, MyCarRequest request) {
        MyCar myCar = new MyCar.MyCarBuilder(resident, request).build();
        myCarRepository.save(myCar);
    }
}

package com.wonil.sinbiapartment.repository;

import com.wonil.sinbiapartment.entity.MyCar;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MyCarRepository extends JpaRepository<MyCar, Long> {
}

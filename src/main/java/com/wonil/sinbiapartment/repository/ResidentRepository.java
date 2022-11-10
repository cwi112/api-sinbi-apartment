package com.wonil.sinbiapartment.repository;

import com.wonil.sinbiapartment.entity.Resident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResidentRepository extends JpaRepository<Resident, Long> {
    //Optional<Resident> findByUsernameAndIsAdminFalse(String username);

    Optional<Resident> findByUsername(String username);
}

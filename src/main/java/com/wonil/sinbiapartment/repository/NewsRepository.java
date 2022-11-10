package com.wonil.sinbiapartment.repository;

import com.wonil.sinbiapartment.entity.News;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsRepository extends JpaRepository<News, Long> {
}

package com.wonil.sinbiapartment.repository;

import com.wonil.sinbiapartment.entity.NewsComments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsCommentsRepository extends JpaRepository<NewsComments, Long> {
}

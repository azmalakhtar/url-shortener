package com.github.azmalakhtar.short_url;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LongUrlRepository extends JpaRepository<LongUrl, Long>{
}

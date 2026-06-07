package com.it211_ss20_02.repository;

import com.it211_ss20_02.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}
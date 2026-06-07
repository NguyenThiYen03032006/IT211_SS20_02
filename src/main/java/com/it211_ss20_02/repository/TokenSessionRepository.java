package com.it211_ss20_02.repository;

import com.it211_ss20_02.entity.Account;
import com.it211_ss20_02.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession> findByRefreshTokenValueAndIsRevokedFalseAndIsExpiredFalse(
            String refreshTokenValue
    );

    List<TokenSession> findAllByAccountAndIsRevokedFalseAndIsExpiredFalse(Account account);
}
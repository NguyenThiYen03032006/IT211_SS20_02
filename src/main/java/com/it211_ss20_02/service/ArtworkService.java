package com.it211_ss20_02.service;

import com.it211_ss20_02.dto.ArtworkDTO;
import com.it211_ss20_02.entity.Account;
import com.it211_ss20_02.repository.AccountRepository;
import com.it211_ss20_02.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getArtworksForCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Account currentAccount = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        List<String> authorities = SecurityContextHolder.getContext()
                .getAuthentication()
                .getAuthorities()
                .stream()
                .map(authority -> authority.getAuthority())
                .toList();

        boolean isAdmin = authorities.stream()
                .anyMatch(role -> role.equals("ROLE_ADMIN"));

        return artworkRepository.findAll()
                .stream()
                .filter(artwork -> {
                    if (isAdmin) {
                        return true;
                    }

                    return artwork.getIsPublished()
                            || artwork.getOwner().getId().equals(currentAccount.getId());
                })
                .map(artwork -> ArtworkDTO.builder()
                        .id(artwork.getId())
                        .title(artwork.getTitle())
                        .description(artwork.getDescription())
                        .isPublished(artwork.getIsPublished())
                        .ownerUsername(artwork.getOwner().getUsername())
                        .build())
                .toList();
    }
}
package org.springframework.boot.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.proxy.UserProxy;
import org.springframework.boot.service.RedisTokenService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisTokenServiceImpl implements RedisTokenService {

    private final RedisTemplate<String, UserProxy> redisTemplate;

    @Override
    public UserDetails getUserDetailsByToken(String token) {
        try {
            UserProxy userPrincipalDTO = redisTemplate.opsForValue().get(token);

            if (userPrincipalDTO == null) {
                return null;
            }
            List<SimpleGrantedAuthority> authorities = userPrincipalDTO.getAuthorities().stream()
                    .map(SimpleGrantedAuthority::new)
                    .collect(Collectors.toList());
            return User.builder()
                    .username(userPrincipalDTO.getUsername())
                    .password("")
                    .authorities(authorities)
                    .build();

        } catch (Exception e) {
            log.error("Error fetching UserDetails from Redis for token: {}", token, e);
            return null;
        }
    }
}

package com.example.configuration.redis;

import com.example.proxy.UserProxy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisTemplateConfiguration {

    private final org.springframework.data.redis.core.RedisTemplate<String, UserProxy> redisTemplate;

    public void saveUserDetails(String token, UserDetails userDetails) {
        UserProxy dto = UserProxy.builder()
                .username(userDetails.getUsername())
                .authorities(userDetails.getAuthorities().stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.toList()))
                .build();

        redisTemplate.opsForValue().set(token, dto, 3600000, TimeUnit.MILLISECONDS);
    }

    public Set<String> getKeys() {
        return redisTemplate.keys("*");
    }

    public void deleteUserDetails(String token) {
        redisTemplate.delete(token);
    }

    public boolean hasKey(String token) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(token));
    }

}

package org.springframework.boot.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface RedisTokenService {
    UserDetails getUserDetailsByToken(String token);
}

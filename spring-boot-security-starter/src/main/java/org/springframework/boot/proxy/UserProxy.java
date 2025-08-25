package org.springframework.boot.proxy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProxy implements Serializable {

    private String username;

    private List<String> authorities;

    private String password;

    private String email;
}

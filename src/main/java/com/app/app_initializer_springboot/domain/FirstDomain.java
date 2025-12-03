package com.app.app_initializer_springboot.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

// para pegar o que vier do BODY e eu poder utilizar sem fazer uma gambiarra e usando algo pronto do framework

@Getter
@Setter
@AllArgsConstructor

public class FirstDomain {
    private String name;
    private String email;
    private String id;
}

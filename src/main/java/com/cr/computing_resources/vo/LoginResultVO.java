package com.cr.computing_resources.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResultVO<T> {

    private String token;
    private T userInfo;
}

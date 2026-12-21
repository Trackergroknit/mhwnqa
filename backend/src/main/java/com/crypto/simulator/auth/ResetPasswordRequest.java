// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package com.crypto.simulator.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResetPasswordRequest {
    private String email;
    private String code;
    private String newPassword;
}

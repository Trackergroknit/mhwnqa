// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package com.crypto.simulator.trade;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private String symbol;
    private BigDecimal quantity;
}

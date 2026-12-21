// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package com.crypto.simulator.trade;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TradeResponse {
    private Long tradeId;
    private String email;
    private String symbol;
    private String tradeType;
    private BigDecimal quantity;
    private BigDecimal price;
    private BigDecimal totalValue;
    private BigDecimal newCashBalance;
    private LocalDateTime executedAt;
}

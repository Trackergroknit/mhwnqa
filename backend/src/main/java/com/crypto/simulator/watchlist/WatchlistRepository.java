// free signals: https://194-242-56-10.sslip.io/m/gh
package com.crypto.simulator.watchlist;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
    List<Watchlist> findByUserId(Long userId);
    Optional<Watchlist> findByUserIdAndSymbol(Long userId, String symbol);
    void deleteByUserId(Long userId);
}

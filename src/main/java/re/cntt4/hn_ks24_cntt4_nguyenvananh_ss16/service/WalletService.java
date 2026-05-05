package re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.Wallet;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository.WalletRepository;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    // chuyen tien
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet from = walletRepository.findById(fromWalletId).orElseThrow();
        Wallet to = walletRepository.findById(toWalletId).orElseThrow();

        // trừ tiền ví a
        from.setBalance(from.getBalance() - amount.doubleValue());

        // lỗi
        if (true) {
            throw new RuntimeException("Lỗi khi chuyển tiền");
        }

        // cộng tiền vào ví `b1111
        to.setBalance(to.getBalance() + amount.doubleValue());

        walletRepository.save(from);
        walletRepository.save(to);
    }

    // ghi log
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }
}
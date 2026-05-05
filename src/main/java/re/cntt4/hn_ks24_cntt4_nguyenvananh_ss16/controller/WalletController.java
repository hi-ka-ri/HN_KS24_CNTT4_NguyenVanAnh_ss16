package re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.controller;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.TransactionHistory;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.Wallet;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository.TransactionHistoryRepository;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository.WalletRepository;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.service.WalletService;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/wallet")
public class WalletController {

    private final WalletService walletService;
    private final WalletRepository walletRepository;
    private final TransactionHistoryRepository transactionHistoryRepository;

    public WalletController(WalletService walletService,
                            WalletRepository walletRepository,
                            TransactionHistoryRepository transactionHistoryRepository) {
        this.walletService = walletService;
        this.walletRepository = walletRepository;
        this.transactionHistoryRepository = transactionHistoryRepository;
    }
    @GetMapping("/view")
    public String viewWallets(Model model) {
        model.addAttribute("wallets", walletRepository.findAll());
        return "wallet-list";
    }
    @ResponseBody
    @GetMapping("/api/wallets")
    public List<Wallet> getAllWallets() {
        return walletRepository.findAll();
    }
    @ResponseBody
    @GetMapping("/api/transactions")
    public Page<TransactionHistory> getTransactions(
            @RequestParam Long walletId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return transactionHistoryRepository.findByWalletId(walletId, pageable);
    }
    @ResponseBody
    @GetMapping("/api/transactions/large")
    public List<TransactionHistory> getLargeTransactions(
            @RequestParam double amount
    ) {
        return transactionHistoryRepository.findLargeTransactions(amount);
    }
    @ResponseBody
    @PostMapping("/api/transfer")
    public String transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam BigDecimal amount
    ) {
        try {
            walletService.transferMoney(fromId, toId, amount);
            return "Success";
        } catch (Exception e) {
            walletService.saveSystemLog(e.getMessage());
            return "Fail: " + e.getMessage();
        }
    }
}
package re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.seeder;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.TransactionHistory;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.entity.Wallet;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository.TransactionHistoryRepository;
import re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.repository.WalletRepository;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(WalletRepository walletRepo,
                               TransactionHistoryRepository transRepo) {
        return args -> {
            if (walletRepo.count() > 0) return;
            Wallet w1 = new Wallet();
            w1.setBalance(1000);

            Wallet w2 = new Wallet();
            w2.setBalance(500);

            walletRepo.save(w1);
            walletRepo.save(w2);

            // ===== Transaction =====
            TransactionHistory t1 = new TransactionHistory();
            t1.setAmount(200);
            t1.setWallet(w1);

            TransactionHistory t2 = new TransactionHistory();
            t2.setAmount(300);
            t2.setWallet(w1);

            TransactionHistory t3 = new TransactionHistory();
            t3.setAmount(150);
            t3.setWallet(w2);

            transRepo.save(t1);
            transRepo.save(t2);
            transRepo.save(t3);

            System.out.println(">>> Seed dữ liệu thành công!");
        };
    }
}
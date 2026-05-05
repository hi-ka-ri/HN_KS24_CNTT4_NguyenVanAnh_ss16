package re.cntt4.hn_ks24_cntt4_nguyenvananh_ss16.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WalletDTO {
    private Long id;
    @NotNull(message = "Số dư của không được để trống")
    @Min(value = 0, message = "Giá trị không được âm")
    private Double balance;

    public WalletDTO() {}

    public WalletDTO(Long id, double balance) {
        this.id = id;
        this.balance = balance;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
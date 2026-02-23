interface Payable {
    void pay(double amount);
}
abstract class PaymentMethod {
    protected String accountName;
    protected String paymentId;

    public PaymentMethod(String accountName, String paymentId) {
        this.accountName = accountName;
        this.paymentId = paymentId;
    }

    // Phương thức kiểm tra thông tin
    public abstract void validate();
}
class CreditCard extends PaymentMethod implements Payable {
    private String cardNumber;
    private String cvv;
    private double creditLimit;

    public CreditCard(String accountName, String paymentId,
                      String cardNumber, String cvv, double creditLimit) {
        super(accountName, paymentId);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.creditLimit = creditLimit;
    }

    @Override
    public void validate() {
        if (cardNumber.matches("\\d{16}")) {
            System.out.println("Thẻ hợp lệ.");
        } else {
            System.out.println("Số thẻ không hợp lệ!");
        }
    }

    @Override
    public void pay(double amount) {
        if (amount <= creditLimit) {
            creditLimit -= amount;
            System.out.println("Thanh toán " + amount + " bằng Credit Card thành công.");
            System.out.println("Hạn mức còn lại: " + creditLimit);
        } else {
            System.out.println("Vượt quá hạn mức tín dụng!");
        }
    }
}
class EWallet extends PaymentMethod implements Payable {
    private String phoneNumber;
    private double balance;

    public EWallet(String accountName, String paymentId,
                   String phoneNumber, double balance) {
        super(accountName, paymentId);
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public void validate() {
        if (phoneNumber.matches("\\d{10}")) {
            System.out.println("Số điện thoại hợp lệ.");
        } else {
            System.out.println("Số điện thoại không hợp lệ!");
        }
    }

    @Override
    public void pay(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Thanh toán " + amount + " bằng Ví điện tử thành công.");
            System.out.println("Số dư còn lại: " + balance);
        } else {
            System.out.println("Số dư không đủ!");
        }
    }
}
public class BTTH {
    public static void main(String[] args) {

        System.out.println("=== CREDIT CARD ===");
        CreditCard card = new CreditCard(
                "Nguyen Van A",
                "CC001",
                "1234567812345678",
                "123",
                5000
        );
        card.validate();
        card.pay(1200);

        System.out.println("\n=== E-WALLET ===");
        EWallet wallet = new EWallet(
                "Tran Thi B",
                "EW001",
                "0912345678",
                2000
        );
        wallet.validate();
        wallet.pay(500);

        System.out.println("\n=== REWARD POINTS (Anonymous Class) ===");

        // Thanh toán bằng điểm thưởng (1 điểm = 1 đơn vị tiền)
        Payable rewardPayment = new Payable() {
            private int points = 1000;

            @Override
            public void pay(double amount) {
                if (amount <= points) {
                    points -= amount;
                    System.out.println("Thanh toán bằng điểm thưởng: " + amount);
                    System.out.println("Điểm còn lại: " + points);
                } else {
                    System.out.println("Không đủ điểm thưởng!");
                }
            }
        };

        rewardPayment.pay(300);
    }
}

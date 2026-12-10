package btvn;

public class Wallet {
    private int balance = 0; // số dư ban đầu của ví là 0

    public int getBalance() {  // phương thức để lấy số dư hiện tại của ví
        return balance;       
    }
    public boolean topUp(int amount) {  // phương thức để nạp tiền vào ví
        if (amount <= 0 || amount > 500000 - balance) {  // kiểm tra số tiền nạp vào có hợp lệ hay không (không được âm và không vượt quá giới hạn 500000)
            return false;
            
        }
        balance += amount; // nếu hợp lệ thì cộng số tiền nạp vào với số dư hiện tại
        return true;
    }

    public boolean pay(int amount){ // phương thức để thanh toán từ ví
        if (amount <= 0 || amount > balance) { // kiểm tra số tiền thanh toán có hợp lệ hay không (không được âm và không vượt quá số dư hiện tại)
            return false;
            
        }
        balance -= amount; // nếu hợp lệ thì trừ số tiền thanh toán từ số dư hiện tại
        return true;
    }

}

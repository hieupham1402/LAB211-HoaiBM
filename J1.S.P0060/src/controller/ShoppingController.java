/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Person;
import model.Wallet;
import view.ShoppingView;

/**
 *
 * @author Tuan Tran
 */
public class ShoppingController {

    public void run() {
        // (4) Tạo đối tượng ShoppingView để làm việc với người dùng (input/output)
        ShoppingView view = new ShoppingView();
        view.showTitleBill();

        // (6) Gọi view.getNumberOfBills() để người dùng nhập số lượng bill
        // Ví dụ: người dùng nhập 2
        int numberOfBills = view.getNumberOfBills();

        // (7) Khởi tạo mảng bills với kích thước bằng numberOfBills
        int[] bills = new int[numberOfBills];

        // (8) Dùng vòng lặp for để nhập giá trị cho từng bill
        // Nếu numberOfBills = 2 thì vòng lặp chạy 2 lần
        for (int i = 0; i < numberOfBills; i++) {
            // (9) Mỗi lần lặp gọi view.getBillValue(i)
            // Ví dụ:
            //  - Lần 1: nhập bill[0] = 100
            //  - Lần 2: nhập bill[1] = 200
            bills[i] = view.getBillValue(i);
        }

        // (10) Gọi view.getWalletValue() để nhập số tiền hiện có trong ví
        int walletAmount = view.getWalletValue();

        // (11) Tạo đối tượng Person
        // bills: danh sách các bill
        // Wallet: chứa số tiền hiện có của người dùng
        //khởi tạo wallet = cách dùng từ khóa new truyền walletAmount
        Person person = new Person(bills, new Wallet(walletAmount));

        // (12) Gọi hàm calcTotal() để tính tổng tiền của tất cả bill
        // Truyền vào mảng bill lấy từ person
        int total = calcTotal(person.getBills());
        
        // (14) Hiển thị kết quả ra màn hình
        view.showResult(total, payMoney(walletAmount, total));
    }

    
    public int calcTotal(int[] bills) {
        //Khởi tạo biến total để lưu tổng tiền
        int total = 0;
        
        //Duyệt từng bill trong mảng bills
        for (int bill : bills) {
            //Cộng dồn giá trị từng bill vào total
            total = total + bill;
        }
        //Trả về tổng tiền của tất cả bill
        return total;
    }

    // (13) Gọi payMoney(walletAmount, total)
    // Nếu walletAmount >= total → true (mua được)
    // Ngược lại → false (không mua được)
    public boolean payMoney(int amount, int total) {
        return amount >= total;
    }
}

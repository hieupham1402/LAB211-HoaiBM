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
        ShoppingView view = new ShoppingView();
        view.showTitleBill();
        /**
         * Khởi tạo biến numberOfBills và view sẽ gọi hàm getNumberOfBills của package view
         * sau đó tạo mảng bills và cho numberOfBills là giá trị của mảng
         * sử dụng vòng for để lặp lấy giá trị người dùng nhập từ bàn phím 
         * ví dụ người dùng nhập 2  thì sẽ lặp lại 2 lần 
         * sau đó gán bills[i] = view.getBillValue để nhập từng giá trị của bill 
         * vì người dùng nhập 2 lần nên 
         * 1. lặp lần 1 - nhập 100$
         * 2. lặp lần 2 - nhập 200$
         * lần 3 - k thỏa mãn giá trị của người dùng nhập (2)
         * thoát vòng lặp và lưu giá trị vào numberOfBills
         */
        int numberOfBills = view.getNumberOfBills();
        int[] bills = new int[numberOfBills];
        for (int i = 0; i < numberOfBills; i++) {
            bills[i] = view.getBillValue(i);
        }
        /**
         * Khởi tạo biến walletAmount để lấy số dư HIỆN CÓ của người dùng 
         * gọi getWalletValue() để nhập số dư 
         * 
         */
        int walletAmount = view.getWalletValue();
        /**
         * Khởi tạo person truyền vào mảng bills đã nhập ở trên ( line 34)
         * new 1 Wallet và truyền walletAmount (số dư trong ví người dùng)
         */
        Person person = new Person(bills, new Wallet(walletAmount));
        /**
         * tạo biến total và gọi hàm calcTotal 
         * sau đó person đc khởi tạo ở trên sẽ trả về 1 mảng bill  tính tổng số tiền mà bill đó phải trả
         * 
         */
        int total = calcTotal(person.getBills());
        /**
         * sau khi tính xg sẽ gọi hàm showResult của view
         * truyền vào biên total - tổng giá trị của bill
         * và payMoney truyền vào walletAmout và total
         * WalletAmout là số dư của khách và total là tiền cần trả
         * kiểm tra xong sẽ hiển thị hết quả xem có mua đc hay k
         */
        view.showResult(total, payMoney(walletAmount, total));
    }
    /**
     * tạo total = 0
     * và sử dụng vòng for để duyệt các phần tử có trong mảng bill 
     * @param bills
     * @return 
     */
    public int calcTotal(int[] bills) {
        int total = 0;
        for (int bill : bills) {
            total = total + bill;
        }
        //trả về tổng giá trị của bill ví dụ tổng bill = 900$
        return total;
    }

    //truyền vào số dư và total kiểm tra xem số dư >= total thì đc phép mua
    public boolean payMoney(int amount, int total) {
        return amount >= total;
    }
}

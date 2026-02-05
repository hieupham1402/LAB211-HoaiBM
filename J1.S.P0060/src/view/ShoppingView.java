/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import java.util.Scanner;
import view.Validator;

/**
 *
 * @author Tuan Tran
 */
public class ShoppingView {
    //đọc dữ liệu ng dùng nhập từ bàn phím
    // private chỉ để dùng trong package view
    //final tạo 1 lần duy nhất k thay đổi 
    // tránh scanner nheiuef lần gây lỗi bộ nhớ
    private final Scanner scanner = new Scanner(System.in);

    /**
     * Hàm getInput() dùng để hiển thị thông báo nhập và lấy dữ liệu người dùng 
     * nhập vào rồi trả về dạng String.
     * @param prompt
     * @return string
     */
    private String getInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public void showTitleBill() {
        System.out.println("======= Shopping program ==========");
    }

    public int getNumberOfBills() {
        //Lặp vô hạn cho đến khi người dùng nhập đúng
        while (true) {
            try {
                //Gọi Validator.validateInt để kiểm tra dữ liệu nhập
                return Validator.validateInt(getInput("Input number of bill: "), 1, 100);
            } catch (Exception e) {
                // e.getMessage() will return "Number is out of range" or "Invalid format" from Validator
                System.out.println(e.getMessage());
            }
        }
    }

    public int getBillValue(int i) {
        while (true) {
            try {
                //Gọi Validator.validateInt để kiểm tra dữ liệu nhập
                //Giá trị bill phải >= 1
                return Validator.validateInt(getInput("Input value of bill " + (i + 1) + ": "), 1, Integer.MAX_VALUE);
            } catch (Exception e) {
                System.out.println("Invalid bill value! Must be a positive number.");
            }
        }
    }

    public int getWalletValue() {
        while (true) {
            try {
                // Hiển thị yêu cầu nhập số tiền trong ví
                // Gọi Validator.validateInt để kiểm tra dữ liệu
                // Giá trị ví phải là số dương
                return Validator.validateInt(getInput("Input value of wallet: "), 1, Integer.MAX_VALUE);
            } catch (Exception e) {
                System.out.println("Invalid wallet value! Must be a positive number.");
            }
        }
    }

    public void showResult(int total, boolean canPay) {
        //In ra tổng tiền của tất cả bill
        System.out.println("\nThis is total of bill: " + total);

        //Dựa vào biến canPay để hiển thị kết quả
        // true  → đủ tiền → mua được
        // false → không đủ tiền → không mua được
        System.out.println(canPay ? "You can buy it." : "You can’t buy it.");
    }
}

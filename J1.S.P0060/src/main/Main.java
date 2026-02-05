/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import controller.ShoppingController;

/**
 *
 * @author win
 */
public class Main {

    public static void main(String[] args) {
        // (1) Chương trình bắt đầu chạy từ hàm main
        // (2) Tạo đối tượng ShoppingController
        // (3) Gọi hàm run() để điều khiển toàn bộ chương trình
        ShoppingController shoppingController = new ShoppingController();
        shoppingController.run();
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author win
 */
public class Person {

    private Wallet wallet;
    //Mang bill 1 người có nhiều bill
    private int[] bills;

    
    /**
     * Khởi tạo đối tượng Person với các param:
     * @param bills
     * @param wallet 
     */
    public Person(int[] bills, Wallet wallet) {
        this.bills = bills;
        this.wallet = wallet;
    }

    //trả về 1 mảng bill
    public int[] getBills() {
        return bills;
    }
}

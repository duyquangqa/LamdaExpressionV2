/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.duyquang.lamda.main;

import com.duyquang.lamda.core.Salutation;

/**
 *
 * @author nguye
 */
public class Main {

    public static void main(String[] args) {

        //xài interface kiểu truyền thống - new class con đã implements Cha
        SalutationVN loiChao = new SalutationVN();
        loiChao.sayHello("Lệ phí");
        //xài cách2, éo thèmlàm class con implemetn cha
        //xài kiểu onthego, take away
        //CHỈ CẦN NEW VÀ GÕ CODE VÀ CHẤM THÔI

        Salutation helloEN = new Salutation() {
            @Override
            public void sayHello(String msg) {
                System.out.println("Trường ba chữ...RUN");
            }
        }; //VIP

        helloEN.sayHello("Trường 3 chữ");

        //Lamda Expression: cdoe cho cai  hàm abstract
        //gọi nó sau khi code xong
        //loại bỏ luôn cái tên hàm
//            Salutation helloJP = (String msg) -> {System.out.println(msg);};
        //nếu có nhiều hàm
        Salutation helloJP = (String msg) -> {
            System.out.println(msg);
            System.out.println("Lamda rat thú vị");
        };

        helloJP.sayHello("Hello");
    }

}


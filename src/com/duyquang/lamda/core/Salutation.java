/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.duyquang.lamda.core;

/**
 *
 * @author nguye
 */


@FunctionalInterface
public interface Salutation { //là loại interface chỉ có duy nhất 1 hàm abstract
                                //vì chỉ có 1 hàm, dẹp mẹ tên hàm khi xài
                                //vì không có sự nhầm lẫ giữa hàm này với hàm kia
    public void sayHello(String msg); //hàm không có code
                            //lamda expression chỉ được sử dụng khi chơi với interface mà chỉ có 1 hàm duy nhất
    
}

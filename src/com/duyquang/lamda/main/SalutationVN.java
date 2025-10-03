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
public class SalutationVN implements Salutation{

    @Override
    public void sayHello(String msg) {
        System.out.println(msg);
    }
    
}

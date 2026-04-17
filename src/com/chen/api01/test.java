package com.chen.api01;

import java.util.ArrayList;
import java.util.Random;

public class test {
    public static void main(String[] args) {
        String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        char c = str.charAt(new Random().nextInt(str.length()));
        System.out.println(c);
        System.out.println(str.length());
        ArrayList<String> list = new ArrayList<>();
    }


}

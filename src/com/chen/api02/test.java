package com.chen.api02;

import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
       ArrayList<Student> list = new ArrayList<>();
       list.add(new Student("chen", 18, 100001));
       list.add(new Student("wang", 19, 100002));
       list.add(new Student("zhang", 20, 100003));
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).getAge()+list.get(i).getName()+list.get(i).getId());
        }
        System.out.println(find(list,100003));
    }
    public static int find( ArrayList<Student> list,int id)
    {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId()==id) {
                return i;
            }
        }

        return -1;
    }
 }


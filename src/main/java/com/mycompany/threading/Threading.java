package com.mycompany.threading;

import java.io.*;
import java.lang.*;

class Sample extends Thread {

    @Override

    public void run() {

        for (int i = 0; i <= 5; i++) {

            System.out.println("Thread.currentThread().getname()" + " : " + i);

        }
    }
}

public class Threading {

    public static void main(String[] args) {
        Thread t1 = new Sample();

        Thread t2 = new Sample();

        Thread t3 = new Sample();

        t1.start();

        t2.start();

        t3.start();
    }
}

package edu.eci.arsw.math;

import static edu.eci.arsw.math.PiDigits.getDigits;

public class Hilo extends Thread{
    long minHilo;
    Hilo(Long minHilo){
        this.minHilo=minHilo;
    }

    public void run(){

    }

    public byte[] count(int start,int count){
        byte[] prueba = getDigits(start, count);
        return prueba;
    }

}

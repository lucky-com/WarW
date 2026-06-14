package com.war.skill;

public class Power {
    double u,max;
    public Power(double max){
        this.max = max;
    }


    public void increasePower(double x){
        u+=x;
        if(u>max)u=max;
    }

    public double getPower() {
        return u;
    }

    public void setPower(double x) {
        this.u = x;
        if(u>max)u=max;
    }
}

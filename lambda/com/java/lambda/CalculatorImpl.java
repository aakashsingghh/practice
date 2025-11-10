package com.java.lambda;

public class CalculatorImpl{


    public static void main(String[] args)
    {
        ICalculator ca=(a, b)->a+b;
        ISubtraction cs=(a, b)->a-b;
        IMultiplication cm=(a, b)->a*b;
        System.out.println(ca.add(10,20));
        System.out.println(cs.sub(20,10));
        System.out.println(cm.mul(10,20));
    }
}

package com.abstraction;

// abstract class
abstract class Animal {
    // abstract method, it can not have a body
    public abstract void animalSound();

    // this is a regular method
    public void sleep() {
        System.out.println("ZzzZzz");
    }

}

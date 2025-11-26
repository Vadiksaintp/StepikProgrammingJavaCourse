package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static void main(String[] args) {

        Animal animal = new Animal();
        animal.eatFood();
        animal.breathe();
        animal.makeSound();

        Cat cat = new Cat();
        cat.breathe();
        cat.makeSound();
        cat.eatFood();
        cat.makeMeow();
        cat.makeScratch();
        cat.eatFood();
    }
}
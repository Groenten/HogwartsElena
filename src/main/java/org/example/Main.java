package org.example;

import DataBase.Controllers.WizardController;
import Models.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;



public class Main {
    public static void main(String[] args) throws SQLException {
        HouseDAO houseDAO = new HouseDAO();
        House gryffindor = new House("Gryffindor", "Godric Griffindor");
        House slythrin = new House("Slytherin", "Salazar Slytherin");
        House hufflepuff = new House("Hufflepuff", "Helga Huffelpuff");
        House ravenclaw = new House("Ravenclaw", "Rowena Ravenclaw");


        if (houseDAO.getAll().isEmpty()) {
            houseDAO.create(gryffindor);
            houseDAO.create(slythrin);
            houseDAO.create(hufflepuff);
            houseDAO.create(ravenclaw);
        }

        List<House> houses = houseDAO.getAll();
        //houses.forEach(System.out :: println); // esta es una forma de usar el método forEach, que imprima todo(como un toString)
        for (House h : houses) {
            System.out.println(h.toString());
        }
        ;

        WandDAO wandDAO = new WandDAO();
        Wand wand1 = new Wand("Acebo", "Pluma de fénix", 28.0);
        Wand wand2 = new Wand("Espino", "Pelo de unicornio", 23.0);
        Wand wand3 = new Wand("Vid", "Corazón de dragón", 25.4);
        Wand wand4 = new Wand("Sauce", "Pelo de unicornio", 25.4);

      /*  WandDAO.create(wand1);
        WandDAO.create(wand2);
        WandDAO.create(wand3);
        WandDAO.create(wand4);*/

        List<Wand> wands = wandDAO.getAll();
        //houses.forEach(System.out :: println); // esta es una forma de usar el método forEach, que imprima todo(como un toString)
        for (Wand h : wands) {
            System.out.println(h.toString());
        }

        WizardDAO wizardDAO = new WizardDAO();
        Wizard harry = new Wizard("Harry Potter", 17, 9, 9);
        Wizard ron = new Wizard("Ron Weasley", 17, 9, 10);
        Wizard hermione = new Wizard("Hermione Granger", 17, 9, 11);
        Wizard draco = new Wizard("Draco Malfoy", 17, 10, 12);


       /* WizardDAO wizardDAO = new WizardDAO();
       *//* WizardDAO.create(harry);
        WizardDAO.create(ron);
        WizardDAO.create(hermione);
        WizardDAO.create(draco);
*//*
        List<Wizard> wizards = WizardDAO.getAll();
        for(Wizard w : wizards){
            System.out.println(w.toString());
        }*/
        //wizards.forEach(System.out::println);


       /* ron.setName("Ronald Weasly");
        ron.setAge(19);
        ron.setId(3);
        wizardDAO.update(ron);
        System.out.println(ron.toString());*/




       /* System.out.println("Wizards desde BBDD:");
        wizards.forEach(System.out::println);

        System.out.println("Introduce el id de la persona que quieres eliminar: ");
        Scanner sc = new Scanner(System.in);
        WizardDAO.deleteWizard(sc.nextInt());
*/


 /*      System.out.println(gryffindor.toString());
        System.out.println(slythrin.toString());
        System.out.println(hufflepuff.toString());
        System.out.println(ravenclaw.toString());

        System.out.println(wand1.toString());
        System.out.println(wand2.toString());
        System.out.println(wand3.toString());
        System.out.println(wand4.toString());*/
/*

        System.out.println(harry.toString());
        System.out.println(ron.toString());
        System.out.println(hermione.toString());
        System.out.println(draco.toString());
*/







    }
}



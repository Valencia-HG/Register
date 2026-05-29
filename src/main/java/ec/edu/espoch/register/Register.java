/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.register;

import ec.edu.espoch.register.record.Person;
import ec.edu.espoch.register.record.Product;

/**
 *
 * @author PC-02
 */
public class Register {

    public static void main(String[] args) {
        Person person= new Person("Pedro Aguilar", 25);
        System.out.println("Name: "+person.name());
        System.out.println("Age: "+person.age());
        
        Product product = new Product("Maiz", -20);
        product.displayInfo();
    }
}

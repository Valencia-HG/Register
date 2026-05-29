/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.register.record;

/**
 *
 * @author PC-02
 */
public record Product(String name, double price) {

    public Product {
        if (price < 0) {
            System.out.println("No se pueden ingresar valores negativos");
        }
    }
//Adittional methods

    public String displayInfo() {
        return "name:" + name + "price:" + price;
    }
}

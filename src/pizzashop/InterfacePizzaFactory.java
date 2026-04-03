/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzashop;

/**
 *
 * @author mikel
 */
public interface InterfacePizzaFactory 
{
    /**
     * Creates and returns a Pizza of the given type.
     * @param type the type of pizza (e.g. "cheese", "pepperoni")
     * @return the corresponding Pizza object
     */
    public Pizza createPizza(String type);
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pizzashop;

/**
 *
 * @author mikel
 */
public class PizzaBaker 
{
    /**
     * Bakes the given pizza at the specified temperature.
     * DRY: this single method replaces the copies in CheesePizza,
     * PepperoniPizza, and Pizza.
     * @param pizza the pizza to bake
     * @param temp  the temperature to bake at
     */
    public void bake(Pizza pizza, int temp)
    {
        pizza.setBakeTemp(temp);
        // baking logic would go here
    }
}


/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pizzashop;

import java.util.ArrayList;

/**
 * A class that represents a basic pizza
 * @author dancye
 */
public class Pizza 
{
    // OCP FIX: was public — now private with getter/setter
    private int bakeTemp = 100;

    private ArrayList<String> ingredients = new ArrayList<>();

    /**
     * Adds a topping to the pizza's ingredient list.
     * @param topping the topping to add
     */
    public void addTopping(String topping)
    {
        ingredients.add(topping);
    }

    public int getBakeTemp()
    {
        return bakeTemp;
    }

    public void setBakeTemp(int temp)
    {
        if (temp > 0)
        {
            this.bakeTemp = temp;
        }
        else
        {
            System.out.println("Invalid temperature. Must be greater than 0.");
        }
    }

    // NOTE: bake() intentionally removed — see PizzaBaker (SRP fix)
}

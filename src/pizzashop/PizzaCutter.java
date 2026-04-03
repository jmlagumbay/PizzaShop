/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pizzashop;

/**
 * A class that models a pizza cutter.
 * We only ever want one pizza cutter to 
 * cut the pizzas to ensure consistency.
 * Users can choose how many slices to
 * divide the pizza into.
 * Note that the following source was used as a reference in 
 * creating this example:
 * Freeman, E.Freeman, E., Sierra, K., & Bates, B. (2004). Head First Design patterns. Sebastopol, CA: O'Reilly.
 * @author dancye
 */
public class PizzaCutter 
{
    // SINGLETON: holds the single instance
    private static PizzaCutter instance = null;

    // OCP FIX: was public — now private with getter/setter
    private int numSlices = 0;

    // SINGLETON: private constructor — no outside class can call new PizzaCutter()
    private PizzaCutter()
    {
        // intentionally left blank
    }

    /**
     * SINGLETON: Only way to obtain the PizzaCutter instance.
     * @return the single PizzaCutter instance
     */
    public static PizzaCutter getInstance()
    {
        if (instance == null)
        {
            instance = new PizzaCutter();
        }
        return instance;
    }

    public int getNumSlices()
    {
        return numSlices;
    }

    public void setNumSlices(int numSlices)
    {
        if (numSlices > 0)
        {
            this.numSlices = numSlices;
        }
        else
        {
            System.out.println("Invalid number of slices. Must be greater than 0.");
        }
    }
}

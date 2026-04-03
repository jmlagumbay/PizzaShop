
package pizzashop;

/**
 * A class to model pizzas that only have cheese on them
 * Note that the following source was used as a reference in 
 * creating this example:
 * Freeman, E.Freeman, E., Sierra, K., & Bates, B. (2004). Head First Design patterns. Sebastopol, CA: O'Reilly.
@author dancye (original), refactored for ICE 5
 */
public class CheesePizza extends Pizza
{
    public CheesePizza()
    {
        super();
        super.addTopping("cheese");
    }
    // bake() intentionally removed — see PizzaBaker
}


/**
 * Package: design.lld.structural.decorator


 * Definition:
 * ------------
 * The Decorator Design Pattern is a structural pattern that allows
 * behavior to be dynamically added to an object at runtime without
 * modifying its class.

 * Concept:
 * --------
 * - It uses **composition** (HAS-A relationship) instead of inheritance.
 * - You wrap the original object with a "decorator" object.
 * - Multiple decorators can be stacked to extend functionality flexibly.

 * Key Components:
 * ---------------
 * 1. Component (Interface/Abstract Class):
 *    - Defines the common interface for both the original object and decorators.
 *    - Example: BasePizza

 * 2. Concrete Component:
 *    - The original object that we want to decorate.
 *    - Example: Farmhouse/Margherita/VegDelight

 * 3. Decorator (Abstract Class):
 *    - Implements the same interface and has a reference to a Component.
 *    - Delegates calls to the wrapped object.
 *    - Example: ToppingDecorator

 * 4. Concrete Decorators:
 *    - Extend the Decorator class and add new behavior before/after delegation.
 *    - Example: ExtraCheese, Mushroom

 * Real-World Analogy:
 * -------------------
 * Think of a pizza shop:
 * - Base Pizza (PlainPizza) is like a plain Margherita.
 * - You can dynamically add Cheese, Mushroom as "toppings".
 * - Each topping decorates the base pizza without changing the original recipe.

 * Benefits:
 * ---------
 * - Flexible alternative to subclassing.
 * - Avoids "class explosion" problem (e.g., CheesePizza, CheesePepperoniPizza, etc.).
 * - Allows dynamic, runtime addition of features.

 * Example Usage:
 * --------------
 *  BasePizza pizza = new Farmhouse();
 *  ToppingDecorator toppingsPizza = new ExtraCheese(new Mushroom(new Margherita()));


 * Related Patterns:
 * -----------------
 * - Strategy Pattern (focuses on replacing behavior, while Decorator focuses on adding behavior).
 * - Adapter Pattern (changes interface, while Decorator enhances functionality).
 */

package design.lld.structural.decorator;
package test;

import src.ShoppingCart;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

public class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    public   void setUp() {
        cart = new ShoppingCart();
        System.out.println("Setting up individual test");
    }

    @BeforeAll 
    public static void setUpClass() {
        System.out.println("Setting up test class");
    }

    @AfterEach 
    public  void tearDown() {
        cart = null;
        System.out.println("Cleaning up individual tests");
    }

    // Test methods will be added here
    @Test
    public void testAddSingleItem() {
        cart.addItem("Apple", 1.5, 3);
        assertEquals(4.5,cart.calculateTotal(),0.01);
    }

    @Test
    public void testAddSameItemTwice() {
        cart.addItem("Apple", 1.5, 2);
        cart.addItem("Apple", 1.5, 3);
        assertEquals(7.5,cart.calculateTotal(),0.01);
    }

    @Test
    public void testEmptyCartTotal() {
        assertEquals(0,cart.calculateTotal(),0.01);
    }

    @Test
    public void testAddItemWithNegativePrice() {
        assertThrows(IllegalArgumentException.class,() -> 
        {
            cart.addItem("Apple", -1.50, 2);
        });
    }

    @Test
    public void testAddItemWithZeroQuantity() {
        assertThrows(IllegalArgumentException.class,() -> 
        {
            cart.addItem("Apple", -1.50, 0);
        });
    }
}

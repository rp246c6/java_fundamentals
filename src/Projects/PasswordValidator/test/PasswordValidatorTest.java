package test;

import src.PasswordValidator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    private PasswordValidator validator;

    @BeforeEach
    public void setup() {
       validator =new PasswordValidator();
       System.out.println("Initializing test environment");
    }

    @AfterEach 
    public void tearDown() {
        validator = null;
        System.out.println("Test clean up completed");
    }

    @Test 
    public void testValidPasswordBasic() {
        assertEquals(true, validator.validatePassword("Password123@"));
    }

     @Test 
    public void testPasswordStrengthBasic() {
        assertEquals(95,validator.calculateStrengthScore("Password123@"));
    }

    @Test 
    public void testPasswordTooShort() {
        assertEquals(false, validator.validatePassword("abc123"));
    } 

    @Test public void testWeakPasswordScore(){
        assertEquals(40, validator.calculateStrengthScore("password"));
    }

    @Test 
    public void testNullPasswordError(){
        assertThrows(IllegalArgumentException.class, () -> { 
        validator.validatePassword(null); 
    }); 
    }

}

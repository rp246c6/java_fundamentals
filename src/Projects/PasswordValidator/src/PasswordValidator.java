package src;

public class PasswordValidator {

  private static final int MINIMUM_LENGTH = 8;
  private static final int MAXIMUM_LENGTH = 50;

  public boolean validatePassword(String password) {
    // Bug 1: Missing null check - will throw NullPointerException

    if (password == null) { 
     throw new IllegalArgumentException("password cannot be null"); 
    } 


    if (password.length() < MINIMUM_LENGTH || password.length() > MAXIMUM_LENGTH) {
      return false;
    }

    boolean hasUppercase = false;
    boolean hasLowercase = false;
    boolean hasDigit = false;
    boolean hasSpecialChar = false;

    for (char c : password.toCharArray()) {
      if (Character.isUpperCase(c)) {
        hasUppercase = true;
      } else if (Character.isLowerCase(c)) {
        hasLowercase = true;
      } else if (Character.isDigit(c)) {
        hasDigit = true;
      } else if (!Character.isLetterOrDigit(c)) {
        hasSpecialChar = true;
      }
    }

    return hasUppercase && hasLowercase && hasDigit && hasSpecialChar;
  }

  public int calculateStrengthScore(String password) {
    // Bug 2: Missing null check - will throw NullPointerException

    if (password == null) { 
     throw new IllegalArgumentException("password cannot be null"); 
    } 


    if (password.isEmpty()) {
      return 0;
    }

    int score = 0;

    // Length scoring
    if (password.length() >= 8) {
      score += 25;
    }
    if (password.length() >= 12) {
      score += 10;
    }
    if (password.length() >= 16) {
      score += 10;
    }

    // Character type scoring
    boolean hasUppercase = password.matches(".*[A-Z].*");
    boolean hasLowercase = password.matches(".*[a-z].*");
    boolean hasDigit = password.matches(".*\\d.*");
    boolean hasSpecialChar = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

    if (hasUppercase) score += 15;
    if (hasLowercase) score += 15;
    if (hasDigit) score += 15;
    if (hasSpecialChar) score += 15;

    // Bug 3: Score calculation error - multiplying by wrong factor
    //score = score * 2;  // Should not double the score

    return score;
  }
}

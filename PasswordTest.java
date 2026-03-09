public class PasswordTest {

    public static void main(String[] args) {

        String[] testPasswords = {
                "Abc@1234",   // valid
                "abc123",     // less than 8
                "ABC123@",    // no lowercase
                "abc123@",    // no uppercase
                "Abcdefgh",   // no number & special char
                "Abc 123@"    // contains space
        };

        for (String pwd : testPasswords) {

            boolean result = PasswordValidator.validate(pwd);

            if (result)
                System.out.println(pwd + " : VALID");
            else
                System.out.println(pwd + " : INVALID");
        }
    }
}
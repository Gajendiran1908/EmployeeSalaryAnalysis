package employeeproject;

public class NameReverser {

    public String reverseName(String name) {

        String reverse = "";

        for(int i = name.length() - 1; i >= 0; i--) {
            reverse += name.charAt(i);
        }

        return reverse;
    }
}
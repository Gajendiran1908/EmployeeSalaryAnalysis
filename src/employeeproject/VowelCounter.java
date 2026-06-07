package employeeproject;

public class VowelCounter {

    public int countVowels(String name) {

        int count = 0;

        name = name.toLowerCase();

        for(int i = 0; i < name.length(); i++) {

            char ch = name.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }
}
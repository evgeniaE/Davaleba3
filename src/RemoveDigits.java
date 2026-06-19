public class RemoveDigits {

    public String removeDigits(String input) {

        String result = "";

        for (char ch : input.toCharArray()) {

            if (!Character.isDigit(ch)) {
                result += ch;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        String text = "Evgen1ia44";

        RemoveDigits remover = new RemoveDigits();

        System.out.println(text);
        System.out.println(remover.removeDigits(text));
    }
}
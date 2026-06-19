public class URLValidator {

    public boolean isValid(String url) {

        return (url.startsWith("http://") || url.startsWith("https://"))
                && url.contains(".");
    }

    public static void main(String[] args) {

        URLValidator validator = new URLValidator();

        System.out.println(validator.isValid("https://www.youtube.com/"));
        System.out.println(validator.isValid("http://www.w3schools.com/"));
        System.out.println(validator.isValid("google.com"));
    }




}

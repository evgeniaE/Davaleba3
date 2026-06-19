import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class RestaurantMenu {

    private final Map<String, List<String>> menu;

    public RestaurantMenu() {
        menu = new HashMap<>();

        menu.put("სუპები", Arrays.asList("ტომ-იამი", "რამენი", "ფო"));

        menu.put("დესერტები", Arrays.asList("ჩიზქეიქი ", "ნაპოლეონი", "ხვეულა"));

        menu.put("სალათები", Arrays.asList("ცეზარი", "ბერძნული სალათი"));

    }

    public void printMenuForCategory(String category) {

        System.out.println(category + ":");

        menu.getOrDefault(category, List.of())
                .forEach(dish -> System.out.println("  - " + dish));
    }

    public static void main(String[] args) {
        RestaurantMenu restaurantMenu = new RestaurantMenu();

        restaurantMenu.printMenuForCategory("სუპები");
        System.out.println();
        restaurantMenu.printMenuForCategory("დესერტები");
        System.out.println();
        restaurantMenu.printMenuForCategory("სალათები");
    }

}

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeorgianCityGenerator {


    private List<String> cities;
    private Random random;

    public GeorgianCityGenerator() {
        cities = new ArrayList<>();
        random = new Random();

        cities.add("თბილისი – ქართლი");
        cities.add("ბათუმი – აჭარა");
        cities.add("ფოთი – სამეგრელო");
        cities.add("თელავი – კახეთი");
        cities.add("ქუთაისი – იმერეთი");
        cities.add("გორი – შიდა ქართლი");
        cities.add("ახალციხე – სამცხე-ჯავახეთი");
    }

    public String getRandomCity() {
        int index = random.nextInt(cities.size());
        String city = cities.get(index);
        cities.remove(index);
        return city;
    }

    public static void main(String[] args) {
        GeorgianCityGenerator generator = new GeorgianCityGenerator();

            System.out.println(generator.getRandomCity());
            System.out.println(generator.getRandomCity());
            System.out.println(generator.getRandomCity());

        }
}

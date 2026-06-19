import java.util.Arrays;
import java.util.List;

public class WeatherStats {

    List<Integer> temperatures = Arrays.asList(10, 15, -5, 20, 30);

    public void printStats() {

        int sum = 0;
        int min = temperatures.getFirst();
        int max = temperatures.getFirst();

        for (int temp : temperatures) {
            sum += temp;

            if (temp < min) min = temp;
            if (temp > max) max = temp;
        }

        double avg = (double) sum / temperatures.size();

        System.out.println("საშუალო ტემპერატურა: " + avg);
        System.out.println("მინიმალური ტემპერატურა: " + min);
        System.out.println("მაქსიმალური ტემპერატურა: " + max);
    }

    public static void main(String[] args) {
        new WeatherStats().printStats();
    }
}
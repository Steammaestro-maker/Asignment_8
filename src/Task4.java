import java.util.*;

class Temperature {
    private String city;
    private int value;

    public Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    public int getTemperature() {
        return value;
    }

    @Override
    public String toString() {
        return city + " " + value;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Temperature> records = new ArrayList<>();

        int maxTemp = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();
            records.add(new Temperature(city, value));
            if (value > maxTemp) {
                maxTemp = value;
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == maxTemp) {
                System.out.println(t);
            }
        }
        sc.close();
    }
}
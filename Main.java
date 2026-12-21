import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void sirala(ArrayList<Integer> array) {
        int a = 0;

        for (int tur = 0; tur <= 5000; tur++) {
            if (a + 1 >= array.size()) {
                a = 0;
            } else if (array.get(a) > array.get(a + 1)) {
                int gecici = array.get(a);
                array.set(a, array.get(a + 1));
                array.set(a + 1, gecici);
            } else {
                a++;
            }
        }

        System.out.println("Son hali = " + array);
    }

    public static void main(String[] args) {
        ArrayList<Integer> sayilar = new ArrayList<>();
        Random rand = new Random();

        int y = 0;

        while (sayilar.size() < 50) {
            int randomsayi = rand.nextInt(101);
            sayilar.add(y, randomsayi);
            y++;
        }

        System.out.println("İlk hali = " + sayilar);
        sirala(sayilar);
    }
}

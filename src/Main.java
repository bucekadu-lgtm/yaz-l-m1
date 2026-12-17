import java.util.ArrayList;
void main() {
    ArrayList<Integer> sayilar = new ArrayList<Integer>();

    sayilar.add(8);
    sayilar.add(10);
    sayilar.add(6);
    sayilar.add(2);
    sayilar.add(3);
    sayilar.add(5);
    sayilar.add(1);
    sayilar.add(4);
    sayilar.add(7);
    sayilar.add(9);

    System.out.println("İlk hali=" + sayilar);

    for (int i = 0; i < 999; i++) {
        for (int j = 0; j < 9; j++) {
            if (sayilar.get(j) > sayilar.get(j + 1)) {
                int t = sayilar.get(j);
                sayilar.set(j, sayilar.get(j + 1));
                sayilar.set(j + 1, t);
            }
        }
    }

    System.out.println("Son hali=" + sayilar);
}
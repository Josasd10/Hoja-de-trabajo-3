import java.util.Random;

public class NumberGenerator {

    public static Integer[] generateRandomNumbers(int size) {
        Random random = new Random();
        Integer[] numbers = new Integer[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = random.nextInt(10000); // rango 0 - 9999
        }

        return numbers;
    }
}

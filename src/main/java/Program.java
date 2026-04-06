import java.util.Random;
import java.util.Scanner;

public class Program {
    static void simple1(){
        int a;
        double b;
        float p;
        boolean m;
        int []array;
        char ch = 'A';
        String str;

        System.out.println("Вкажіть імя:");
        Scanner input = new Scanner(System.in);
        str = input.nextLine();
        System.out.printf("Привіт, %s!\n", str);
        System.out.println("Вкажіть вік: ");
        str = input.nextLine();
        int age = Integer.parseInt(str);
        System.out.printf("Вам %d роки/років\n",age);

    }
    static void simpleIf(){
        System.out.println("Вкажіть вік: ");
        Scanner scanner = new Scanner(System.in);
        int age2 = Integer.parseInt(scanner.next());
        if(age2>= 23 && age2<=25){
            System.out.println("Ви не можене виїзджати за кордон");
        }
        else if (age2>=25 && age2<60){
            System.out.println("Вас можуть мобілізувати");
        }
        else {
            System.out.println("Ви можете їхати за кордон👍");
        }
    }
    static void names(){
        String [] names = {
                "Мальвіна",
                "Буратіно",
                "Бармалей",
                "Папа карло",
                "Олександр Андрійович"
        };
        for (String name : names){
            System.out.println(name);
        }
    }
    static int random(int min,int max){
        Random rand = new Random();
        int randomInt = min+rand.nextInt(max-min);
        return randomInt;
    }
    static void randomNums(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Вкажіть розмір масиву: ");
        int size = Integer.parseInt(scanner.next());
        Random rand = new Random();
        int []myArray = new int[size];
        for(int i=0; i<size; i++){
            myArray[i] = random(18,30);
        }
        for(var item : myArray){
            System.out.printf("%d\t", item);
        }
    }
    static void multipleTest(){
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Перевірка знань таблички множення!");
        System.out.println("Введіть кількість прикладів для перевірки:");
        int count = scanner.nextInt();

        int correct = 0;

        for (int i = 0; i < count; i++) {
            int a = rand.nextInt(9) + 1; // числа від 1 до 9
            int b = rand.nextInt(9) + 1;

            System.out.printf("Приклад %d: %d × %d = ?\n", i + 1, a, b);
            int answer = scanner.nextInt();

            if (answer == a * b) {
                System.out.println("Правильно!");
                correct++;
            } else {
                System.out.printf("Неправильно. Правильна відповідь: %d\n", a * b);
            }
        }

        System.out.printf("Результат: %d правильних відповідей з %d.\n", correct, count);
    }
    public static void main(String [] args){
        multipleTest();
    }
}

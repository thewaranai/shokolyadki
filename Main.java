import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Сколько у вас денег? ");
        int money = input.nextInt();
        System.out.print("Сколько стоит шоколадка? ");
        int price = input.nextInt();
        System.out.print("За сколько обёрток дают бесплатную шоколадку? ");
        int wraps = input.nextInt();

        int chockos = 0;
        int i = 0;
        while (money != money % price){

            money = money - price;
            i ++;
            chockos++;
            if (i == wraps){
                chockos++;
                i = 0;
            }

        }
        System.out.print("Вы можете получить " + chockos + " шоколадок.");
    }
}
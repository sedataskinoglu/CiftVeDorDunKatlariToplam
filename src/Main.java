import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int gSayi, toplam=0;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.print("bir sayi giriniz:");
            gSayi=sc.nextInt();

            if( gSayi % 4 == 0){
                toplam +=gSayi;
            }

        }while (gSayi % 2 ==0 );
        System.out.println("toplam:" + toplam);

    }
}
import java.util.Scanner;

public class CinemaTicketDemo {

    // Custom checked exception: Kontenjan yetmediğinde kullanılacak


    public static void main(String[] args) {

        CinemaShow show = new CinemaShow("Kampüs Sinema Gecesi", 5, 200);

        Scanner sc = new Scanner(System.in);
        System.out.print("Kaç bilet almak istiyorsunuz? ");

        String input = sc.nextLine();

        try {
            // 1) sayı dönüşümü: sayı değilse NumberFormatException oluşur
            int count = Integer.parseInt(input);

            // 2) iş kuralları: IllegalArgument / NotEnoughSeatsException
            show.buyTickets(count);

            System.out.println("Satış başarılı! Kalan koltuk: " + show.getRemainingSeats());

        } catch (NumberFormatException e) {
            System.out.println("Hata: Lütfen sadece sayı giriniz. (Örn: 2)");

        } catch (IllegalArgumentException e) {
            System.out.println("Hata: " + e.getMessage());

        } catch (NotEnoughSeatsException e) {
            System.out.println("Hata: " + e.getMessage());
            System.out.println("Öneri: En fazla " + e.getMaxPurchasable() + " bilet alabilirsiniz.");

        } finally {
            // finally her durumda çalışır
            show.printReport();
            sc.close();
        }

        System.out.println("\nProgram sonlandı.");
    }
}

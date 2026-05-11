public class CinemaShow {
    private String movieName;
    private int capacity;
    private int sold;
    private double ticketPrice;

    public CinemaShow(String movieName, int capacity, double ticketPrice) {
        this.movieName = movieName;
        this.capacity = capacity;
        this.ticketPrice = ticketPrice;
        this.sold = 0;
    }

    public void buyTickets(int count) throws NotEnoughSeatsException {
        if (count <= 0) {
            throw new IllegalArgumentException("Bilet adedi 1 veya daha büyük olmalıdır.");
        }

        int remaining = capacity - sold;
        if (count > remaining) {
            throw new NotEnoughSeatsException(movieName, count, remaining);
        }

        sold += count;
    }

    public int getRemainingSeats() {
        return capacity - sold;
    }

    public boolean isFull() {
        return getRemainingSeats() == 0;
    }

    public double calculateRevenue() {
        return sold * ticketPrice;
    }

    public void printReport() {
        System.out.println("\n--- SATIŞ RAPORU ---");
        System.out.println("Film: " + movieName);
        System.out.println("Kontenjan: " + capacity);
        System.out.println("Satılan: " + sold);
        System.out.println("Kalan: " + getRemainingSeats());
        System.out.println("Durum: " + (isFull() ? "Dolu" : "Müsait"));
        System.out.println("Hasılat: " + calculateRevenue() + " TL");
    }
}
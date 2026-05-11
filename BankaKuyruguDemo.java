class Musteri {
    String ad;
    String islemTipi;

    public Musteri(String ad, String islemTipi) {
        this.ad = ad;
        this.islemTipi = islemTipi;
    }

    @Override
    public String toString() {
        return ad + " (" + islemTipi + ")";
    }
}

class BankaKuyrugu {
    private Musteri[] kuyruk;
    private int front;        // Baştaki elemanın indeksi
    private int rear;         // Yeni elemanın ekleneceği boş indeks
    private int elemanSayisi; // Kuyruktaki mevcut eleman sayısı
    private int kapasite;

    public BankaKuyrugu(int kapasite) {
        this.kapasite = kapasite;
        kuyruk = new Musteri[kapasite];
        front = 0;
        rear = 0;
        elemanSayisi = 0;
    }

    public boolean bosMu() {
        return elemanSayisi == 0;
    }

    public boolean doluMu() {
        return elemanSayisi == kapasite;
    }

    public void enqueue(Musteri musteri) {
        if (doluMu()) { // Doluysa ekleme yapılamaz
            System.out.println("Kuyruk dolu! " + musteri + " eklenemedi.");
            return;
        }

        kuyruk[rear] = musteri; // Yeni elemanı rear konumuna ekle

        rear++; // rear'ı bir sonraki boş konuma ilerlet
        if (rear == kapasite) {
            rear = 0; // Sona geldiyse başa sar
        }

        elemanSayisi++; // Eleman sayısını artır

        System.out.println(musteri + " kuyruğa eklendi.");
    }

    public Musteri dequeue() {
        if (bosMu()) { // Boşsa çıkarma yapılamaz
            System.out.println("Kuyruk boş! Çıkarılacak müşteri yok.");
            return null;
        }

        Musteri cikan = kuyruk[front]; // Baştaki elemanı al
        kuyruk[front] = null; // Görsel takip için hücreyi temizle

        front++; // front'u bir sonraki elemana ilerlet
        if (front == kapasite) {
            front = 0; // Sona geldiyse başa sar
        }

        elemanSayisi--; // Eleman sayısını azalt

        System.out.println(cikan + " işlem için çağrıldı.");
        return cikan;
    }

    public Musteri peek() {
        if (bosMu()) {
            System.out.println("Kuyruk boş!");
            return null;
        }
        return kuyruk[front]; // Baştaki elemanı göster ama çıkarma
    }

    public int size() {
        return elemanSayisi;
    }

    public void kuyruguGoster() {
        if (bosMu()) {
            System.out.println("Kuyruk şu an boş.");
            return;
        }

        System.out.println("Kuyruktaki müşteriler:");
        int indeks = front; // Yazdırmaya front'tan başla

        for (int i = 0; i < elemanSayisi; i++) {
            System.out.println((i + 1) + ". " + kuyruk[indeks]);

            indeks++;
            if (indeks == kapasite) {
                indeks = 0; // Yazdırırken de sona gelince başa sar
            }
        }
    }

    public void durumYazdir() {
        System.out.println("Front = " + front +
                ", Rear = " + rear +
                ", Eleman Sayısı = " + elemanSayisi);
    }
}

public class BankaKuyruguDemo {
    public static void main(String[] args) {
        BankaKuyrugu kuyruk = new BankaKuyrugu(3); // Kuyruk kapasitesi 3

        kuyruk.enqueue(new Musteri("Ayşe", "Para Yatırma"));
        kuyruk.enqueue(new Musteri("Mehmet", "Para Çekme"));
        kuyruk.enqueue(new Musteri("Zeynep", "Fatura Ödeme"));

        kuyruk.kuyruguGoster();
        kuyruk.durumYazdir();

        System.out.println("\nSıradaki müşteri: " + kuyruk.peek());

        System.out.println("\n--- Bir müşteri işlendi ---");
        kuyruk.dequeue();

        kuyruk.kuyruguGoster();
        kuyruk.durumYazdir();

        System.out.println("\n--- Yeni müşteriler geldi ---");
        kuyruk.enqueue(new Musteri("Ali", "Hesap Açma"));
        kuyruk.enqueue(new Musteri("Elif", "Kredi Başvurusu")); // Doluysa eklenemez

        kuyruk.kuyruguGoster();
        kuyruk.durumYazdir();

        System.out.println("\n--- Tüm müşteriler sırayla işleniyor ---");
        while (!kuyruk.bosMu()) { // Kuyruk boşalana kadar çıkar
            kuyruk.dequeue();
        }

        kuyruk.kuyruguGoster();
        kuyruk.durumYazdir();
    }
}
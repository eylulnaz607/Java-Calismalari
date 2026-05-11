public class KantinSiparisDemo {

    // Gerçek hayat nesnesi
    static class Siparis {
        String siparisNo;
        String ogrenci;
        String urun;

        Siparis(String siparisNo, String ogrenci, String urun) {
            this.siparisNo = siparisNo;
            this.ogrenci = ogrenci;
            this.urun = urun;
        }

        @Override
        public String toString() {
            return siparisNo + " | " + ogrenci + " -> " + urun;
        }
    }

    // Node (Düğüm)
    static class Dugum {
        Siparis veri;
        Dugum sonraki;

        Dugum(Siparis veri) {
            this.veri = veri;
        }
    }

    // Tek yönlü bağlı liste ile kuyruk
    static class SiparisListesi {
        private Dugum basDugum;  // listenin ilk düğümü
        private Dugum sonDugum;  // listenin son düğümü
        private int boyut;

        // Sona ekle (normal sipariş)
        public void siparisAl(Siparis s) {
            Dugum yeni = new Dugum(s);

            if (basDugum == null) {           // boşsa
                basDugum = sonDugum = yeni;
            } else {                      // doluysa
                sonDugum.sonraki = yeni;   // tail -> yeni
                sonDugum = yeni;           // tail güncelle
            }
            boyut++;
        }

        // Başa ekle (acil/VIP sipariş)
        public void acilSiparisAl(Siparis s) {
            Dugum yeni = new Dugum(s);

            yeni.sonraki = basDugum;  // yeni -> eski baş
            basDugum = yeni;          // baş güncelle

            if (sonDugum == null) { // liste boştuysa tail de bu olur
                sonDugum = yeni;
            }
            boyut++;
        }

        // Baştan çıkar (sipariş hazırlandı/teslim edildi)
        public Siparis siradakiSiparisiHazirla() {
            if (basDugum == null) return null;

            Siparis hazirlanan = basDugum.veri;
            basDugum = basDugum.sonraki;   // baş bir sonraki düğüme kayar
            boyut--;

            if (basDugum == null) {   // liste boşaldıysa tail de null olmalı
                sonDugum = null;
            }
            return hazirlanan;
        }

        // Sipariş iptali: ortadan silme (anahtar = siparisNo)
        public boolean siparisIptalEt(String siparisNo) {
            if (basDugum == null) return false; // liste boşsa silinecek sipariş yok

            // Baştaki düğüm silinecekse
            if (basDugum.veri.siparisNo.equals(siparisNo)) {
                basDugum = basDugum.sonraki; // başı bir sonraki düğüme kaydır
                boyut--; // eleman sayısını azalt
                if (basDugum == null) sonDugum = null; // liste boşaldıysa son da null olur
                return true; // silme başarılı
            }

            // Ortada veya sonda arama için iki referans
            Dugum onceki = basDugum; // bir önceki düğüm
            Dugum etkin = basDugum.sonraki; // kontrol edilen düğüm

            while (etkin != null && !etkin.veri.siparisNo.equals(siparisNo)) {
                onceki = etkin; // bir adım ilerle
                etkin = etkin.sonraki; // bir sonraki düğüme geç
            }

            if (etkin == null) return false; // sipariş bulunamadı

            onceki.sonraki = etkin.sonraki; // etkin düğümü zincirden çıkar

            if (etkin == sonDugum) { // silinen düğüm sondaysa
                sonDugum = onceki; // son düğümü güncelle
            }

            boyut--; // eleman sayısını azalt
            return true; // silme başarılı
        }

        // Sipariş var mı? (lineer arama)
        public Siparis bul(String siparisNo) {
            Dugum etkin = basDugum;
            while (etkin != null) {
                if (etkin.veri.siparisNo.equals(siparisNo)) return etkin.veri;
                etkin = etkin.sonraki;
            }
            return null;
        }

        public void listele() {
            System.out.println("\n--- KUYRUK (boyut=" + boyut + ") ---");
            Dugum etkin = basDugum;
            while (etkin != null) {
                System.out.println(etkin.veri);
                etkin = etkin.sonraki;
            }
            if (basDugum == null) System.out.println("(boş)");
        }
    }

    public static void main(String[] args) {
        SiparisListesi siparisListesi = new SiparisListesi();

        // Normal siparişler (sona eklenir)
        siparisListesi.siparisAl(new Siparis("S001", "Ayşe", "Tost"));
        siparisListesi.siparisAl(new Siparis("S002", "Mehmet", "Ayran"));
        siparisListesi.siparisAl(new Siparis("S003", "Zeynep", "Sandviç"));
        siparisListesi.listele();

        // Acil/VIP sipariş (başa eklenir)
        siparisListesi.acilSiparisAl(new Siparis("VIP01", "Müdür", "Türk Kahvesi"));
        siparisListesi.listele();

        // Hazırlanan sipariş (baştan çıkar)
        Siparis hazir = siparisListesi.siradakiSiparisiHazirla();
        System.out.println("\nHazırlandı: " + hazir);
        siparisListesi.listele();

        // İptal: ortadan silme (pointer güncelleme)
        boolean iptal = siparisListesi.siparisIptalEt("S002");
        System.out.println("\nS002 iptal edildi mi? " + iptal);
        siparisListesi.listele();

        // Arama
        Siparis aranan = siparisListesi.bul("S003");
        System.out.println("\nS003 bulundu: " + (aranan != null ? aranan : "Yok"));
    }
}
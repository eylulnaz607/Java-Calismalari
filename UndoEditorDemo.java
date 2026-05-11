public class UndoEditorDemo {

    // Yapılan işlemi tutacak sınıf
    static class Action {
        String type;   // İşlem tipi: "ADD" veya "DELETE"
        String data;   // İşlemle ilgili metin bilgisi

        public Action(String type, String data) {
            this.type = type;   // İşlem tipini ata
            this.data = data;   // İşlem verisini ata
        }
    }

    // Kendi stack yapımız
    static class ActionStack {
        private Action[] items; // Action nesnelerini tutan dizi
        private int top;        // Stack'in en üst indeksini tutar

        public ActionStack(int capacity) {
            items = new Action[capacity]; // Belirtilen kapasitede dizi oluştur
            top = -1;                     // Başlangıçta stack boş
        }

        public void push(Action action) {
            if (top == items.length - 1) {                // Stack dolu mu kontrol et
                throw new IllegalStateException("Stack dolu");
            }
            items[++top] = action;                        // top'u artır, elemanı ekle
        }

        public Action pop() {
            if (isEmpty()) {                              // Stack boş mu kontrol et
                throw new IllegalStateException("Stack boş");
            }
            return items[top--];                          // Üstteki elemanı döndür, top'u azalt
        }

        public Action peek() {
            if (isEmpty()) {                              // Stack boş mu kontrol et
                throw new IllegalStateException("Stack boş");
            }
            return items[top];                            // Sadece üstteki elemanı göster
        }

        public boolean isEmpty() {
            return top == -1;                             // top -1 ise stack boştur
        }
    }

    // Basit metin editörü
    static class TextEditor {
        private StringBuilder text;   // Metni tutar
        private ActionStack history;  // Yapılan işlemlerin geçmişini tutar

        public TextEditor(int capacity) {
            text = new StringBuilder();           // Başlangıçta boş metin
            history = new ActionStack(capacity);  // Belirtilen kapasitede geçmiş stack'i
        }

        // Metin ekleme
        public void write(String str) {
            text.append(str);                             // Metnin sonuna yeni yazıyı ekle
            history.push(new Action("ADD", str));        // Yapılan ekleme işlemini stack'e kaydet
            System.out.println("Yazıldı: " + str);       // Bilgi mesajı
            System.out.println("Metin: " + text);        // Güncel metni yazdır
        }

        // Sondan k karakter silme
        public void delete(int k) {
            if (k > text.length()) {                     // Silinecek karakter sayısı metinden büyük mü?
                k = text.length();                       // Büyükse tamamını sil
            }

            String deleted = text.substring(text.length() - k); // Silinecek kısmı al
            text.delete(text.length() - k, text.length());      // Bu kısmı metinden sil

            history.push(new Action("DELETE", deleted)); // Silme işlemini stack'e kaydet
            System.out.println("Silindi: " + deleted);   // Silinen kısmı yazdır
            System.out.println("Metin: " + text);        // Güncel metni yazdır
        }

        // Son işlemi geri al
        public void undo() {
            if (history.isEmpty()) {                     // Geri alınacak işlem var mı?
                System.out.println("Geri alınacak işlem yok.");
                return;                                  // Yoksa metottan çık
            }

            Action lastAction = history.pop();           // En son işlemi stack'ten al

            if (lastAction.type.equals("ADD")) {         // Son işlem ekleme ise
                text.delete(text.length() - lastAction.data.length(), text.length()); // Eklenen kısmı sil
                System.out.println("Undo -> Eklenen geri alındı: " + lastAction.data);
            } else if (lastAction.type.equals("DELETE")) { // Son işlem silme ise
                text.append(lastAction.data);            // Silinen kısmı tekrar ekle
                System.out.println("Undo -> Silinen geri getirildi: " + lastAction.data);
            }

            System.out.println("Metin: " + text);        // Geri alma sonrası metni yazdır
        }

        public void showText() {
            System.out.println("Güncel metin: " + text); // O anki metni göster
        }
    }

    public static void main(String[] args) {
        TextEditor editor = new TextEditor(20); // 20 kapasiteli işlem geçmişi ile editör oluştur

        editor.write("Merhaba");    // Metne "Merhaba" ekle
        editor.write(" Dünya");     // Metne " Dünya" ekle
        editor.delete(3);           // Sondan 3 karakter sil
        editor.undo();              // Son işlemi geri al (silinen kısmı geri getir)
        editor.undo();              // Bir önceki işlemi geri al (" Dünya" eklemesini geri al)
        editor.showText();          // Son durumu ekrana yazdır
    }
}
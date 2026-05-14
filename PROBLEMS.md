# Faz 0: Başlangıç Kodunun Sorunları

## Kendi Tespitlerim (Sorunlar)

1. **İndirim Kurallarının Sabit Kodlanması (Hardcoded Discount Rules):** `Cart` sınıfı içindeki `calculateTotal` metodunda if-else zincirleriyle indirim tipleri kontrol ediliyor. Yeni bir indirim kuralı (örneğin "Yılbaşı İndirimi") eklemek için mevcut kodu değiştirmek gerekiyor. Bu durum Açık/Kapalı Prensibini (Open/Closed Principle) ihlal eder.
2. **Ödeme Yöntemlerinin Sınıfa Gömülmesi:** `checkout` metodu, ödeme yöntemlerini if-else ile kontrol ediyor. Yeni bir ödeme sistemi eklendiğinde yine mevcut kod değiştirilmek zorunda.
3. **Tek Sorumluluk Prensibi (SRP) İhlali:** `Cart` sınıfı hem sepet tutmayı, hem indirim hesaplamayı, hem ödeme almayı, hem de bildirim göndermeyi üstlenmiş durumda (God Object / God Class problemi). Sınıfın tek bir değişme nedeni olmalıdır.
4. **Nesne Yaratımının Esnek Olmaması:** `Main` sınıfı içinde `Product` nesneleri `new` anahtar kelimesiyle doğrudan yaratılıyor. Nesne yaratım mantığı karmaşıklaştığında (örneğin veritabanından veri çekme, spesifik ürün alt tipleri oluşturma) bu kod çok kirlenecek.
5. **Bildirim Sisteminin Birbirine Bağlı Olması:** `checkout` sonrasında e-posta ve SMS gönderim işlemleri doğrudan metoda yazılmış. Müşteri sadece SMS istese veya sisteme "Push Notification" eklense, bu metot yine değiştirilmek zorunda kalacak.

## AI Ne Gördü, Ben Ne Gördüm? Farklar Neler?

**AI'ın Önerdiği Prompt Sonucu Söyledikleri:**
- AI, `calculateTotal` ve `checkout` metotlarındaki if-else yapılarının OCP'yi (Açık-Kapalı Prensibi) bozduğunu tespit etti ve **Strategy** örüntüsünü önerdi.
- Birden fazla sorumluluğun tek sınıfta olmasını (SRP ihlali) gördü. Bildirimler için **Observer** örüntüsünü önerdi.
- Nesne yaratımı için **Factory Method** kullanılabileceğini belirtti.
- Ayrıca indirimlerin üst üste eklenebilmesi için (örneğin hem öğrenci hem sezon indirimi) **Decorator** örüntüsünün uygun olabileceğini fark etti.

**Benim Gördüklerimle Karşılaştırma:**
Genel olarak temel sorun tespitlerimiz aynı (SRP ihlali, if-else blokları, sıkı bağımlılık). Benim tespit edemediğim ama AI'ın önerdiği çok iyi bir fikir, birden fazla indirimin aynı anda uygulanabilmesi durumu için *Decorator* örüntüsüydü. Ben sadece if-else ile tek indirimli düşünmüştüm, AI'ın vizyonu ile *Decorator* mantığını da kullanabileceğimi anladım.

# Faz 3: AI Log (Behavioral Patterns)

## Soru (Prompt):
"Ödeme işlemlerinde sadece 'CREDIT_CARD' gibi String tipleriyle işlem yapıyorum, PayPal gibi yeni yöntemler eklendiğinde if-else yazmak istemiyorum. Ayrıca ödeme sonrasında e-posta veya SMS gönderme işlemleri için yeni bildirim tipleri eklendiğinde kodu bozmadan nasıl yaparım? Pair programming yapalım."

## Tartışma ve Gelişim:
- **Ben:** Ödeme tiplerini nasıl soyutlayabilirim?
- **AI:** Strategy örüntüsü tam bunun içindir. Bir `PaymentStrategy` interface'i tanımla. İçine `pay(amount)` metodu koy. Sonra `CreditCardStrategy` ve `PayPalStrategy` sınıfları ile bunu uygula.
- **Ben:** Anladım, peki bildirimler için ne yapacağız? Observer uygun mu?
- **AI:** Kesinlikle! Bir `OrderSubject` (Yayıncı) sınıfı oluştur. Bildirim almak isteyenleri (E-posta, SMS) bu sınıfa kayıt (attach) et. Sipariş tamamlandığında `notifyObservers` metodunu çağır, hepsine haber gitsin.
- **Ben:** Facade içine bu ikisini nasıl entegre ederim?
- **AI:** `CheckoutFacade` sınıfına constructorda `OrderSubject`'i ver. `checkout` metodunun parametresi olarak da `PaymentStrategy` al. Böylece Facade sınıfı hiçbir ödeme ve bildirim detayına bağlı kalmaz (OCP sağlanır).

## Benim Uygulamam ve AI Refleksiyonu:
- **Süre:** Yaklaşık 35-40 dk pair programming yaptık.
- **AI olmadan bu faz ne kadar sürerdi?** Strategy kısmını kolay yapardım ama Observer entegrasyonunda ve Facade ile bağlamasında zorlanabilirdim. Muhtemelen 2 saatten fazla sürerdi.
- **AI nerede yanılttı?** Başlangıçta Observer için `PropertyChangeListener` kullanmamı tavsiye etti (Java yerleşik) fakat ödevin daha temiz ve anlaşılır olması için custom bir `OrderObserver` interface'i yazmayı tercih ettik. Bu kararı ben verdim çünkü Java'nın yerleşik yapıları projeyi biraz "sihirli" hale getirebiliyor.

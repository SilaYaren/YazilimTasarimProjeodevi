# Faz 2: AI Log (Structural Patterns)

## Soru (Prompt):
"Sepet sınıfımdaki `calculateTotal` metodunda if-else ile çeşitli indirim tipleri var. Fakat ben aynı anda hem Öğrenci hem de Sezon indirimini uygulamak istiyorum. Bunun için uygun bir tasarım örüntüsü ne olabilir?
Ayrıca, `checkout` metodunun içerisinde stok kontrolü, ödeme alma ve bildirim gönderme işlemleri birbirine girmiş durumda. Bu karmaşıklığı istemci (Main) kodundan nasıl gizlerim? Adapter mı kullanmalıyım yoksa Facade mı? Farkını açıkla."

## AI'ın Yanıtı (Özet):
- **İndirimler için:** AI, birden fazla özelliği veya davranışı dinamik olarak iç içe geçirebilmek için **Decorator** örüntüsünü önerdi. `Cart` sınıfını bir arayüzden (`CartComponent`) türetip, daha sonra dekoratör sınıfları (`StudentDiscountDecorator`, `SeasonalDiscountDecorator`) yazarak sepetin etrafını sarabileceğimi (wrap) söyledi.
- **Checkout Karmaşıklığı için (Adapter vs. Facade):** AI, **Facade** örüntüsünün uygun olduğunu söyledi. "Adapter, birbiriyle uyumsuz iki arayüzü (interface) uyumlu hale getirmek için kullanılır. Facade ise karmaşık alt sistemleri tek ve basit bir arayüz arkasına saklamak için kullanılır" şeklinde açıkladı. Checkout işleminin stok, ödeme ve bildirim gibi alt sistemleri bir araya getirmesi gerektiğinden bir `CheckoutFacade` sınıfı kullanmamı tavsiye etti.

## Benim Uygulamam ve Karşılaştırma:
- **Ne uyguladım:** AI'ın önerilerini harfiyen kendi senaryoma uyarladım. `CartComponent` arayüzünü tanımladım. `StudentDiscountDecorator` ve `SeasonalDiscountDecorator` yazdım. Checkout süreci için de `InventoryService`, `PaymentService` ve `NotificationService` gibi alt servisleri oluşturup, `CheckoutFacade` arkasına sakladım.
- **Farklı/Aynı:** Kararlar tamamen örtüştü. Özellikle Decorator sayesinde if-else bloklarından kurtulup OCP'yi çok iyi uyguladığımı düşünüyorum. Facade ise `Cart` sınıfını God Class olmaktan bir adım daha kurtardı.
- **Hata Tespiti:** AI bir ara `Decorator` sınıfında indirim hesaplarken `Wrappee` null olabilir kontrolünü unuttu (teorik kodda). Ben kendi kodumda uygularken bunu doğrudan structure içinde güvenceye aldım.

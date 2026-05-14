# Tasarım Örüntüleri Raporu

## Faz 1: Creational (Yaratımsal) Örüntüler

### Factory Method Örüntüsü
- **Nerede Uygulandı:** `ProductFactory.java` sınıfında ve `Product` yapısında uygulandı.
- **Neden Uygulandı:** `Main` sınıfında (ya da gelecekteki herhangi bir serviste) `Product` nesneleri oluşturulurken alt sınıflara (ör. `ElectronicProduct`, `ClothingProduct`) sıkı sıkıya bağlı (tightly coupled) olmamak için uygulandı. Başlangıçta nesneler doğrudan `new Product(...)` ile oluşturuluyordu. Ürünlerin tipleri (elektronik, giyim) farklılaştığında if-else/switch yapıları her yeri kirletecekti. Nesne yaratma sorumluluğu tek bir merkeze (Factory) taşındı.
- **Ne Kazanıldı:** 
  - Nesne yaratma işlemleri merkezi hale geldi, kod tekrarı önlendi.
  - OCP (Açık-Kapalı Prensibi) sağlandı: Yeni bir ürün tipi (örneğin `BookProduct`) eklendiğinde sadece Factory'e yeni bir `case` ekleyeceğiz ve yeni sınıfı tanımlayacağız. İstemci (Client/Main) kodu hiç değişmeyecek.
  - SRP (Tek Sorumluluk Prensibi) desteklendi: İstemci sınıf sadece ürünleri kullanmayı bilir, nasıl üretileceklerini bilmez.

## Faz 2: Structural (Yapısal) Örüntüler

### Decorator Örüntüsü
- **Nerede Uygulandı:** `CartComponent` arayüzü ve `CartDecorator` alt sınıflarında (`StudentDiscountDecorator`, `SeasonalDiscountDecorator`) uygulandı.
- **Neden Uygulandı:** Önceden `Cart` içindeki `calculateTotal` metodu if-else bloklarıyla doluydu ve sadece tek bir indirim uygulanabiliyordu. İndirimlerin dinamik olarak birbirine eklenebilmesi gerekiyordu.
- **Ne Kazanıldı:** OCP tamamen sağlandı. Yeni bir indirim tipi geldiğinde sadece yeni bir Decorator sınıfı yazacağız. Mevcut hiçbir kodu değiştirmeyeceğiz. Ayrıca birden fazla indirim iç içe (wrap edilerek) uygulanabilir hale geldi.

### Facade Örüntüsü
- **Nerede Uygulandı:** `CheckoutFacade` sınıfı ile `InventoryService`, `PaymentService` alt sınıflarında uygulandı.
- **Neden Uygulandı:** `Cart` sınıfı, checkout işlemi sırasında çok fazla iş (ödeme, bildirim vb.) yapıyordu ve sınıflar arası iletişim çok yüksekti.
- **Ne Kazanıldı:** İstemci (`Main` sınıfı) sadece `checkoutFacade.checkout(...)` çağrısı yaparak süreci başlatır. Karmaşık alt sistemler istemciden soyutlandı. Sınıf bağımlılıkları (coupling) azaldı.

## Faz 3: Behavioral (Davranışsal) Örüntüler

### Strategy Örüntüsü
- **Nerede Uygulandı:** `PaymentStrategy` arayüzü ve alt sınıflarında (`CreditCardStrategy`, `PayPalStrategy`) uygulandı. Ayrıca `PaymentService` sınıfı bu arayüzü kullanacak şekilde güncellendi.
- **Neden Uygulandı:** Önceden ödeme yöntemleri bir `String` olarak alınıp içeride işleniyordu. Yeni bir ödeme yöntemi eklendiğinde `PaymentService` kodunun değiştirilmesi gerekiyordu.
- **Ne Kazanıldı:** OCP tamamen sağlandı. Yeni bir ödeme yöntemi (örneğin Kripto) eklemek için sadece `PaymentStrategy` arayüzünü uygulayan yeni bir sınıf yaratmak yeterli.

### Observer Örüntüsü
- **Nerede Uygulandı:** `OrderSubject` (Yayıncı) ve `OrderObserver` arayüzü ile bunu uygulayan `EmailNotificationObserver`, `SmsNotificationObserver` sınıflarında.
- **Neden Uygulandı:** Checkout işlemi tamamlandığında farklı kanallardan (E-posta, SMS vb.) bildirim gönderilmesi gerekiyordu. Her yeni bildirim kanalı eklendiğinde `CheckoutFacade` kodunu değiştirmek zorunda kalmamak için.
- **Ne Kazanıldı:** Gevşek bağlılık (Loose Coupling) elde edildi. `CheckoutFacade` sadece bir `OrderSubject`'e `notifyObservers` der, kimlerin bu bildirimi dinlediğiyle ilgilenmez. Yeni bir bildirim servisi eklemek veya çıkarmak çalışma anında (runtime) bile mümkündür.



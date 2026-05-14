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
- **Nerede Uygulandı:** `CheckoutFacade` sınıfı ile `InventoryService`, `PaymentService`, `NotificationService` alt sınıflarında uygulandı.
- **Neden Uygulandı:** `Cart` sınıfı, checkout işlemi sırasında çok fazla iş (ödeme, bildirim vb.) yapıyordu ve sınıflar arası iletişim çok yüksekti.
- **Ne Kazanıldı:** İstemci (`Main` sınıfı) sadece `checkoutFacade.checkout(...)` çağrısı yaparak süreci başlatır. Karmaşık alt sistemler istemciden soyutlandı. Sınıf bağımlılıkları (coupling) azaldı.


# Seçim: D - E-Ticaret Sepeti
**Gerekçe:** E-ticaret sepetlerindeki indirim hesaplamaları ve ödeme adımları sıklıkla genişlemeye ihtiyaç duyar (yeni indirim tipleri, yeni ödeme yöntemleri vs.). Bu durum, tasarım örüntülerinin (Strategy, Decorator, Factory gibi) önemini anlamak ve uygulamak için mükemmel bir senaryo sunar.

# E-Ticaret Sepeti Sistemi (E-Commerce Cart System)

Bu proje, bir e-ticaret sepeti sisteminin zaman içinde tasarım örüntüleri (Design Patterns) kullanılarak nasıl daha esnek, genişletilebilir ve bakımı kolay hale getirilebileceğini gösteren evrimsel bir çalışmadır.

## Kullanılan Örüntüler
- **Faz 1 (Creational) - Factory Method:** `Product` nesnelerinin (`ElectronicProduct`, `ClothingProduct`, vb.) yaratılmasını merkezileştirip, if-else bloklarından kurtulmak için `ProductFactory` kullanıldı.
- **Faz 2 (Structural) - Decorator:** Sepetteki ürünlere uygulanacak indirimleri dinamik olarak üst üste ekleyebilmek (wrap etmek) için `StudentDiscountDecorator` ve `SeasonalDiscountDecorator` kullanıldı.
- **Faz 2 (Structural) - Facade:** Sipariş tamamlama sürecindeki (stok kontrolü, ödeme, bildirim vb.) karmaşıklığı istemciden gizlemek için `CheckoutFacade` sınıfı oluşturuldu.
- **Faz 3 (Behavioral) - Strategy:** Ödeme yöntemlerini (Kredi Kartı, PayPal) `if-else` kullanmadan esnekçe ekleyebilmek için `PaymentStrategy` arayüzü uygulandı. OCP (Açık-Kapalı Prensibi) sağlandı.
- **Faz 3 (Behavioral) - Observer:** Sipariş onaylandıktan sonra farklı kanallara (SMS, E-posta) bildirim gönderebilmek için `OrderSubject` ve `OrderObserver` yapısı kuruldu. OCP ve Loose Coupling (gevşek bağ) sağlandı.

## Mimari Diyagram (Görsel)
Aşağıdaki UML diyagramı, son faz (Faz 3) itibarıyla sistemdeki bileşenleri ve aralarındaki ilişkiyi göstermektedir:

```mermaid
classDiagram
    class Main
    
    %% Creational
    class ProductFactory {
        +createProduct(type, name, price) Product
    }
    class Product {
        <<abstract>>
    }
    
    %% Structural (Decorator)
    class CartComponent {
        <<interface>>
        +calculateTotal() double
    }
    class Cart
    class CartDecorator {
        <<abstract>>
    }
    
    %% Structural (Facade)
    class CheckoutFacade {
        +checkout(cart, paymentStrategy)
    }
    class InventoryService
    class PaymentService
    
    %% Behavioral (Strategy)
    class PaymentStrategy {
        <<interface>>
        +pay(amount)
    }
    
    %% Behavioral (Observer)
    class OrderSubject {
        +attach(observer)
        +notifyObservers(message)
    }
    class OrderObserver {
        <<interface>>
        +update(message)
    }

    Main ..> ProductFactory
    ProductFactory ..> Product
    Main ..> CheckoutFacade
    
    CartComponent <|.. Cart
    CartComponent <|.. CartDecorator
    CartDecorator o-- CartComponent
    
    CheckoutFacade *-- InventoryService
    CheckoutFacade *-- PaymentService
    CheckoutFacade *-- OrderSubject
    
    PaymentService ..> PaymentStrategy
    OrderSubject o-- OrderObserver
```

## GitHub & CI
Proje branchleri şu şekildedir:
- `main` (tüm fazların birleştiği yer)
- `phase-1` (Factory)
- `phase-2` (Decorator, Facade)
- `phase-3` (Strategy, Observer)

Ayrıca `.github/workflows/ci.yml` dosyasında bir GitHub Actions CI pipeline'ı mevcuttur. Bu sayede her push/PR işleminde Java kodu otomatik olarak derlenmektedir.

## Nasıl Çalıştırılır?
Java ile projeyi derleyip `com.ecommerce.Main` sınıfını çalıştırabilirsiniz.
Örneğin terminalden:
```bash
javac src/main/java/com/ecommerce/**/*.java src/main/java/com/ecommerce/*.java
java -cp src/main/java com.ecommerce.Main
```

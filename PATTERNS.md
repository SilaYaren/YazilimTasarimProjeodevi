# Tasarım Örüntüleri Raporu

## Faz 1: Creational (Yaratımsal) Örüntüler

### Factory Method Örüntüsü
- **Nerede Uygulandı:** `ProductFactory.java` sınıfında ve `Product` yapısında uygulandı.
- **Neden Uygulandı:** `Main` sınıfında (ya da gelecekteki herhangi bir serviste) `Product` nesneleri oluşturulurken alt sınıflara (ör. `ElectronicProduct`, `ClothingProduct`) sıkı sıkıya bağlı (tightly coupled) olmamak için uygulandı. Başlangıçta nesneler doğrudan `new Product(...)` ile oluşturuluyordu. Ürünlerin tipleri (elektronik, giyim) farklılaştığında if-else/switch yapıları her yeri kirletecekti. Nesne yaratma sorumluluğu tek bir merkeze (Factory) taşındı.
- **Ne Kazanıldı:** 
  - Nesne yaratma işlemleri merkezi hale geldi, kod tekrarı önlendi.
  - OCP (Açık-Kapalı Prensibi) sağlandı: Yeni bir ürün tipi (örneğin `BookProduct`) eklendiğinde sadece Factory'e yeni bir `case` ekleyeceğiz ve yeni sınıfı tanımlayacağız. İstemci (Client/Main) kodu hiç değişmeyecek.
  - SRP (Tek Sorumluluk Prensibi) desteklendi: İstemci sınıf sadece ürünleri kullanmayı bilir, nasıl üretileceklerini bilmez.

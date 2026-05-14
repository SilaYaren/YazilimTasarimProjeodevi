# Faz 1: AI Log (Creational Patterns)

## Soru (Prompt):
"E-ticaret sepeti projemde Product nesneleri doğrudan Main sınıfı içerisinde `new` anahtar kelimesi ile ve 'tip' parametresi verilerek yaratılıyor. Bu nesne yaratımını daha esnek bir hale getirmek için hangi Creational örüntüyü kullanmalıyım? Bana bu konuda bir Factory Method örneği verir misin?"

## AI'ın Yanıtı (Özet):
AI, `Product` sınıfının sadece bir özellik (tip değişkeni) tuttuğunu ama aslında `Electronic`, `Food` gibi farklı davranışlara veya özelliklere sahip alt sınıflar olması gerektiğini belirtti. Bunun için **Factory Method** veya daha basiti olan **Simple Factory** örüntüsünü önerdi. Bir `ProductFactory` sınıfı oluşturup, `createProduct` adında statik bir metot tanımlamayı tavsiye etti. Metodun ürün tipine göre (String) doğru alt sınıfı örnekleyip döndürmesini sağlayan bir kod parçası paylaştı.

## Benim Uygulamam ve Karşılaştırma:
- **Ne uyguladım:** AI'ın önerdiği gibi `Product` sınıfını *abstract* hale getirdim ve `ElectronicProduct`, `ClothingProduct`, `FoodProduct` alt sınıflarını oluşturdum. Ardından `ProductFactory` sınıfı yazarak nesne üretim işini merkezi bir metotta (switch-case kullanarak) topladım.
- **Farklı/Aynı:** AI'ın önerisiyle benim uygulamam aynı doğrultuda oldu. Çünkü en uygun çözüm gerçekten de nesne yaratımını bir Factory'e devretmekti. AI daha soyut ve jenerik bir factory önermişti, ben kendi senaryoma (Elektronik, Giyim, Gıda) özel spesifik nesnelerle bunu detaylandırdım.

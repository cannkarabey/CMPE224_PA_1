PDF'teki (CMPE 224-343 Programming Homework 1) tüm gereksinimler, kurallar ve yapılması gerekenler aşağıda adım adım özetlenmiştir.

---------- Bölüm 1: Genel Kurallar ve Zaman Çizelgesi ----------

Teslim Tarihi (Deadline): Ödev için son teslim tarihi 26 Ekim 2025 Pazar, 23:55'tir.

Grup Çalışması: Ödevi yalnızca 2 kişilik gruplar halinde tamamlayabilirsiniz.

Eğer bir partner ile çalışacaksanız, her iki kişinin de ismini LMS'te paylaşılan Excel dosyasına 13 Ekim Pazartesi 23:59'a kadar eklemeniz gerekmektedir.

Bu tarihten sonra listeye isim eklenemez ve ödevi bireysel yapmak zorunda kalırsınız.

Soru Sorma Yöntemleri: Ödevle ilgili sorular sadece şu iki yolla kabul edilecektir:

Moodle Forumu: Moodle'daki "HW Question-and-Answer (Q&A) Forum".

Recitation Saatleri: İki adet Q&A saati Zoom üzerinden yapılacaktır:

17 Ekim Cuma, 18:00-19:00

24 Ekim Cuma, 18:00-19:00

Ayrıca, dersin tutorları (Alperen Karadağ, Aysel Arpacı, Mert Temür) da ofis saatlerinde yardımcı olabilirler.

Soruları sormadan önce ödev dökümanını iyice okumuş olmanız beklenmektedir.

Değerlendirici: Ödev, TA Deniz Merve Uzun tarafından notlandırılacaktır.




---------- Bölüm 2: Programlama Görevi - Temel Gereksinimler ----------

Bu ödevde iki adet programlama sorusunu çözmeniz gerekmektedir.

Zorunlu Veri Yapısı: Kendi graf (graph) veri yapınızı ders kitabınızdan esinlenerek adjacency list (komşuluk listeleri) kullanarak tasarlamalı ve uygulamalısınız.

Kısıtlama: Hiçbir harici kütüphane veya .jar dosyası kullanmanıza izin verilmemektedir.

Önemli: Graf veri yapısı kullanılmadan yapılan çözümler değerlendirilmeyecektir.

Metod İsimleri: Size verilen metod isimlerini DEĞİŞTİREMEZSİNİZ. Ancak, gerekirse ek veri üyeleri (data members) veya üye fonksiyonlar (member functions) tanımlayabilirsiniz.

Sınıf İsimleri: Sınıf (class) isimleriniz ödev tanımında gösterildiği gibi OLMALIDIR.




---------- Bölüm 3: Soru 1 (25 Puan) - Kritik Köprüler ----------

Senaryo: Bir takımada ülkesindeki adaları (city node / vertex) birbirine bağlayan deniz köprüleri (two-way route / edge) ağı üzerinde çalışıyorsunuz.

Amaç: "Kritik köprüleri" tespit etmeniz gerekiyor. Kritik köprü, arızalanması veya bakıma alınması durumunda ülkenin bazı kısımlarını (adaları) tamamen izole bırakan, yani ağı bölen köprüdür.

Görevleriniz:

Ağdaki tüm kritik köprüleri belirleyen bir program uygulayın.

Bulduğunuz her kritik köprüyü, (u, v) adaları şeklinde leksikografik (sözlük sırasına göre) sıralı olarak basın.

Son olarak, bulunan toplam kritik köprü sayısını basın.

Girdi Formatı (Input):

İlk satırda iki tam sayı: $N$ (toplam ada/vertex sayısı) ve $M$ (toplam köprü/edge sayısı). Adalar 0'dan $N-1$'e kadar etiketlidir.

Sonraki $M$ satırda iki tam sayı: $U$ ve $V$. Bu, $U$ ve $V$ adaları arasında çift yönlü ($U \leftrightarrow V$) bir köprü olduğunu gösterir.

Paralel köprü veya self-loop (kendi kendine köprü) bulunmamaktadır.

Çıktı Formatı (Output):

İlk satıra "Bridge list:" metnini basın.

Takip eden satırlara, her kritik köprüyü temsil eden (u, v) çiftini "u v" şeklinde (arada boşluk) basın.

Çiftler leksikografik olarak sıralanmalıdır (önce u'ya, sonra v'ye göre).

Son satıra: "Total bridges: K" (K = bulunan toplam kritik köprü sayısı) formatında basın.

Eğer hiç kritik köprü yoksa, sadece "Total bridges: 0" basın.




---------- Bölüm 4: Soru 2 (25 Puan) - Müzeler (Bipartite Kontrolü) ----------

Senaryo: Bir müze bölgesindeki kalabalık akışını yönetiyorsunuz. Müzeler (landmark / vertex) ve aralarındaki yaya geçitleri (two-way corridor / edge) bir ağ oluşturur.

Amaç: Ağı "Mavi" ve "Altın" olmak üzere iki gruba ayırmanın mümkün olup olmadığını kontrol etmek. Kural, her koridorun (edge) daima bir Mavi müzeyi bir Altın müzeye bağlamasıdır. Bu, grafiğin 2-renkli (2-colorable) veya Bipartite olup olmadığını kontrol etmektir.

Görevleriniz:

Grafikteki tüm bağlı alt ağları (connected subnetworks/components) tespit edin.

Her alt ağ için, Breadth-First Search (BFS) kullanarak 2-renkli (Bipartite) olup olmadığını kontrol edin.

Eğer bir component Bipartite değilse, BFS sırasında bulduğunuz bir adet tek-uzunluklu döngüyü (odd-length cycle) kanıt olarak basın.

Girdi Formatı (Input):

İlk satırda: $N$ (toplam müze/vertex sayısı, 0'dan $N-1$'e) ve $M$ (toplam koridor/edge sayısı).

Sonraki $M$ satırda: $U$ ve $V$ (iki müze arasındaki çift yönlü koridor).

Grafik bağlı olmayabilir (disconnected), birden fazla component içerebilir.

Çıktı Formatı (Output):

Component'leri, içerdikleri en küçük vertex ID'sine göre artan sırada işleyin.

Eğer component Bipartite ise: "Component i: Bipartite" basın.

Eğer Bipartite değilse: "Component i: Not Bipartite" basın VE bir sonraki satıra "Odd cycle: v0 v1 v2 ... v0" formatında bulduğunuz tek-uzunluklu döngüyü basın (döngü başladığı yerde bitmeli).




---------- Bölüm 5: Kodlama Standartları ve Yorumlama ----------

Dokümantasyon: Java kaynak kodlarınız ÇOK İYİ YORUMLANMIŞ (WELL DOCUMENTED) olmalıdır; bu, notunuzun bir parçasıdır.

Dosya Başı Bilgisi: Her Java dosyasının başına ID, isim, section ve ödev numarası gibi bilgileri içeren bir başlık eklemelisiniz (PDF'te örnek verilmiştir).

Fonksiyon Yorumları: Her fonksiyonun başına, o fonksiyonu açıklayan (Özet, Önkoşul, Sonkoşul) detaylı yorumlar eklemelisiniz (PDF'te örnek verilmiştir).

Girintileme (Indentation): Kodunuzun düzgün girintilenmiş olmasına dikkat edin.




---------- Bölüm 6: Raporlama (PA Rapor Formatı) ----------

Kodlamaya ek olarak, maksimum 3 sayfalık bir PDF raporu hazırlamanız gerekmektedir.

Rapor el yazısı olmamalıdır.

Rapor, aşağıdaki bölümleri sırasıyla içermelidir:

Information (%2.5): ID, isim, section, ödev numarası bilgileriniz.

Problem Statement and Code Design (%15): Problemin kısa bir özeti ve göreviniz. Çözümünüzün modüler tasarım mantığını gösteren bir structure chart (yapı şeması) oluşturmalısınız (PowerPoint vb. kullanılabilir).

Implementation and Functionality (%20): Her bir alt modülü (programı) açıklayın. Her modülün girdi/çıktı parametrelerini (isimleri ve tipleri) ve kullandığı pseudocode (sözde kod) algoritmasını ekleyin.

Testing (%7.5): Programınızın kilit test noktalarını belirleyen bir tester class (test sınıfı) sağlamalısınız. Bu sınıf, verilen örnekler dışında ek test verileri üretmeli. Hangi testin neyi kontrol ettiğini açıklayın. Programdaki hataları (yanlış sonuç veren testleri) açıklayın.

Final Assessments (%5): Aşağıdaki 5 soruyu kısaca yanıtlayın:

Bu ödevi tamamlarken zorlandığınız noktalar nelerdi?

Hangi kısımlar sizin için en zorlayıcıydı?

Ödevin hangi yönlerini sevdiniz? Ne öğrendiniz?

Yapay zeka (AI) araçları (ChatGPT, Gemini vb.) kullandınız mı?

Kullandıysanız (4a), hangilerini ve nasıl (konsept anlama, mantık kontrolü, debug, yorum yazdırma vb.)?

(4b) Son teslim ettiğiniz işin kendi anlayışınızı ve özgün çalışmanızı yansıttığından nasıl emin oldunuz?

(5) AI yardımı (eğer kullandıysanız) öğrenme sürecinizi nasıl etkiledi?

(5b) Akademik çalışmalarda AI kullanırken uygulanması gereken etik sınırlar sizce nelerdir?




---------- Bölüm 7: Teslimat ve Notlandırma ----------

Teslimat Yöntemi:

Kodlarınızı (Java) LMS üzerindeki VPL'ye yüklemelisiniz. VPL'ye yüklenmeyen kodlar notlandırılmaz.

Hazırladığınız PDF Raporu LMS'teki submission place (ödev teslim alanı) kısmına yüklemelisiniz.

Hardcopy (basılı kopya) teslimatı yoktur.

Geç Teslim: Geç teslim edilen her gün için 20 puan düşülecektir.

Not Dağılmı:

Kodlar (%50):

Soru 1 (%25) ve Soru 2 (%25).

Dağılım: %15 VPL (mevcut testler), %15 Gizli testler, %20 Probleme yaklaşım.

Rapor (%50):

Soru 1 (%25) ve Soru 2 (%25).

Dağılım: %2.5 Bilgi, %15 Problem/Tasarım, %20 Implementasyon, %7.5 Test, %5 Final Değerlendirme.
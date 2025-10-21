Here is the summary of all requirements, rules, and tasks from the PDF (CMPE 224-343 Programming Homework 1), step-by-step, in English.

---------- Section 1: General Rules and Timeline ----------

Deadline: The final submission deadline for the assignment is Sunday, October 26, 2025, at 23:55.

Group Work: You are allowed to complete this assignment in groups of only 2 people.

If you choose to work with a partner, you must add both of your names to the Excel file shared on LMS by Monday, October 13, at 23:59.

No more names can be added after this deadline, and you will have to complete the assignment individually.

Methods for Asking Questions: Questions related to the homework will only be accepted via these two options:

Moodle Forum: The "HW Question-and-Answer (Q&A) Forum" on Moodle.

Recitation Hours: Two Q&A hours will be held via Zoom:

Friday, October 17, 18:00-19:00

Friday, October 24, 18:00-19:00

Additionally, the course tutors (Alperen Karadağ, Aysel Arpacı, Mert Temür) can help during their office hours.

You are expected to have read the homework document thoroughly before asking questions.

Grader: The assignment will be graded by TA Deniz Merve Uzun.

---------- Section 2: Programming Task - Core Requirements ----------

In this assignment, you are required to solve two programming problems.

Mandatory Data Structure: You must design and implement your own graph data structure using adjacency lists, taking inspiration from your textbook.

Restriction: You are not allowed to use any external library or .jar file.

Important: Any solutions that do not use a graph data structure will not be evaluated.

Method Names: You ARE NOT ALLOWED to modify the given method names. However, you may define additional data members or member functions if necessary.

Class Names: Your class names MUST BE as shown in the homework description.

---------- Section 3: Question 1 (25 Points) - Critical Bridges ----------

Scenario: You are working on a network of sea bridges (two-way route / edge) that connect the islands (city node / vertex) of an archipelago nation.

Objective: You need to identify "critical bridges." A critical bridge is one whose failure or closure for maintenance would completely isolate some parts (islands) of the country, i.e., disconnect the network.

Your Tasks:

Implement a program that identifies all critical bridges in the network.

Print each critical bridge you find as a pair of islands (u, v), ordered lexicographically (by dictionary order).

Finally, print the total number of critical bridges found.

Input Format:

The first line contains two integers: $N$ (total number of islands/vertices) and $M$ (total number of bridges/edges). Islands are labeled from 0 to $N-1$.

The next $M$ lines each contain two integers: $U$ and $V$. This indicates a two-way ($U \leftrightarrow V$) bridge between islands $U$ and $V$.

There are no parallel bridges or self-loops.

Output Format:

On the first line, print the text "Bridge list:".

On the following lines, print each (u, v) pair representing a critical bridge as "u v" (with a space in between).

The pairs must be listed lexicographically (sorted first by u, then by v).

On the final line: Print in the format "Total bridges: K" (K = total number of critical bridges found).

If there are no critical bridges, print only "Total bridges: 0".

---------- Section 4: Question 2 (25 Points) - Museums (Bipartite Check) ----------

Scenario: You are managing crowd flow in a museum district. Museums (landmark / vertex) and the pedestrian passages between them (two-way corridor / edge) form a network.

Objective: To check if it's possible to divide the network into two groups, "Blue" and "Gold." The rule is that every corridor (edge) must always connect a Blue museum to a Gold museum. This is checking if the graph is 2-colorable or Bipartite.

Your Tasks:

Detect all connected subnetworks (components) in the graph.

For each subnetwork, check if it is 2-colorable (Bipartite) using Breadth-First Search (BFS).

If a component is not Bipartite, print one odd-length cycle found during your BFS as a witness.

Input Format:

The first line: $N$ (total number of museums/vertices, from 0 to $N-1$) and $M$ (total number of corridors/edges).

The next $M$ lines: $U$ and $V$ (a two-way corridor between two museums).

The graph may be disconnected (contain multiple components).

Output Format:

Process the components in increasing order of their smallest vertex ID.

If the component is Bipartite: Print "Component i: Bipartite".

If it is not Bipartite: Print "Component i: Not Bipartite" AND on the next line, print the odd-length cycle you found in the format "Odd cycle: v0 v1 v2 ... v0" (the cycle must start and end at the same vertex).

---------- Section 5: Coding Standards and Commenting ----------

Documentation: Your Java source code must be WELL DOCUMENTED; this is part of your grade.

File Header Information: You must add a header at the beginning of every Java file containing information like your ID, name, section, and assignment number (an example is provided in the PDF).

Function Comments: You must add detailed comments at the beginning of each function explaining it (Summary, Precondition, Postcondition) (an example is provided in the PDF).

Indentation: Pay attention to proper indentation in your code.

---------- Section 6: Reporting (PA Report Format) ----------

In addition to the code, you must prepare a maximum 3-page PDF report.

The report must not be hand-written.

The report must include the following sections in order:

Information (2.5%): Your ID, name, section, and assignment number.

Problem Statement and Code Design (15%): A brief summary of the problem and your task. You must create a structure chart (e.g., using PowerPoint) showing the modular design rationale of your solution.

Implementation and Functionality (20%): Describe each sub-module (program). Include the input/output parameters (names and types) for each module, as well as the pseudocode algorithm it uses.

Testing (7.5%): You must provide a tester class that identifies key test points of your program. This class should generate additional test data (apart from the given samples). Explain what each test is checking. Describe any program bugs (tests with incorrect results).

Final Assessments (5%): Briefly answer the following 5 questions:

What were the trouble points in completing this assignment?

Which parts were the most challenging for you?

What did you like about the assignment? What did you learn from it?

Did you use any Artificial Intelligence (AI) tools (e.g., ChatGPT, Gemini, etc.)?

(4a) If yes, specify which tools you used and how (e.g., to clarify a concept, check logic, debug, or generate comments).

(4b) How did you ensure that your final submission reflects your own understanding and original work?

(5) How did AI assistance (if used) affect your learning process?

(5b) What are the ethical boundaries you think should apply when using AI in academic work?

---------- Section 7: Submission and Grading ----------

Submission Method:

You must upload your code (Java) to VPL on LMS. Code not uploaded to VPL will not be graded.

You must upload your prepared PDF Report to the submission place on LMS.

Hardcopy submission is not needed.

Late Submission: 20 points will be deducted for each late day.

Grading Distribution:

Codes (50%):

Question 1 (25%) and Question 2 (25%).

Distribution: 15% VPL (available test cases), 15% Hidden test cases, 20% Approach to the problem.

Report (50%):

Question 1 (25%) and Question 2 (25%).

Distribution: 2.5% Information, 15% Problem/Design, 20% Implementation, 7.5% Testing, 5% Final Assessments.

----------------------------------------------------------------------------------------------

PDF'teki (CMPE 224-343 Programming Homework 1) tüm gereksinimlerin, kuralların ve yapılması gerekenlerin adım adım özeti aşağıdadır.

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

(4a) Kullandıysanız, hangilerini ve nasıl (konsept anlama, mantık kontrolü, debug, yorum yazdırma vb.)?

(4b) Son teslim ettiğiniz işin kendi anlayışınızı ve özgün çalışmanızı yansıttığından nasıl emin oldunuz?

(5) AI yardımı (eğer kullandıysanız) öğrenme sürecinizi nasıl etkiledi?

(5b) Akademik çalışmalarda AI kullanırken uygulanması gereken etik sınırlar sizce nelerdir?

---------- Bölüm 7: Teslimat ve Notlandırma ----------

Teslimat Yöntemi:

Kodlarınızı (Java) LMS üzerindeki VPL'ye yüklemelisiniz. VPL'ye yüklenmeyen kodlar notlandırılmaz.

Hazırladığınız PDF Raporu LMS'teki submission place (ödev teslim alanı) kısmına yüklemelisiniz.

Hardcopy (basılı kopya) teslimatı yoktur.

Geç Teslim: Geç teslim edilen her gün için 20 puan düşülecektir.

Not Dağılımı:

Kodlar (%50):

Soru 1 (%25) ve Soru 2 (%25).

Dağılım: %15 VPL (mevcut testler), %15 Gizli testler, %20 Probleme yaklaşım.

Rapor (%50):

Soru 1 (%25) ve Soru 2 (%25).

Dağılım: %2.5 Bilgi, %15 Problem/Tasarım, %20 Implementasyon, %7.5 Test, %5 Final Değerlendirme.

----------------------------------------------------------------------------------------------
 # 🛡️ Siber Tehdit Simülasyon ve Analiz Platformu (v1.0)

## 📖 Proje Hakkında

Bu proje, küresel siber saldırı trafiğini gerçek zamanlı olarak simüle eden, analiz eden ve üç boyutlu (3D) bir dünya haritası üzerinde görselleştiren web tabanlı bir Siber Güvenlik Operasyon Merkezi (SOC) arayüzüdür.

Uygulama, görünmez olan ağ trafiğini (DDoS, Phishing, SQL Injection) görünür hale getirerek, "Cyberpunk" temalı bir arayüzde anlık durum farkındalığı sağlar.

## 🚀 Özellikler

🌍 3D Dünya Haritası: Globe.gl teknolojisi ile saldırıların kaynak ve hedef ülkeler arasında uçuştuğu interaktif harita.

⚡ Canlı Saldırı Simülatörü: Backend tarafında çalışan, rastgele ve mantıksal (Örn: %40 DDoS, %30 SQL) veri üreten Java motoru.

📍 Detaylı Lokasyon: Sadece ülke değil, ilçe/şehir bazlı (Örn: İstanbul - Zeytinburnu) kaynak gösterimi.

📊 Grafiksel Analiz: Anlık akan verilerin Pasta ve Çubuk grafikleriyle istatistiksel raporlaması.

🔐 Güvenlik: Spring Security ile korunan, özel tasarımlı giriş paneli.

🎨 Cyberpunk UI: Neon turkuaz ve siyah tonlarının hakim olduğu modern arayüz.

## 🛠️ Teknolojiler

Backend: Java 17, Spring Boot, Maven

Frontend: HTML5, CSS3, JavaScript

Kütüphaneler: Globe.gl (3D), Chart.js (Grafik), Thymeleaf

Veri İletişimi: REST API (JSON)

## 💻 Sistem Gereksinimleri

Projeyi sorunsuz çalıştırmak için bilgisayarınızda şunların bulunması önerilir:

İşletim Sistemi: Windows, macOS veya Linux

RAM: En az 4GB (8GB önerilir)

Java: JDK 17 veya üzeri kurulu olmalıdır.

## ⚙️ Kurulum ve Çalıştırma (Hızlı Başlatma)

IDE kurmadan, sadece terminal üzerinden çalıştırmak için:

## Projeyi Klonlayın:

```git clone https://github.com/Emindonmez/siber-saldiri-analiz.git```

```cd siber-saldiri-haritasi```


## Projeyi Başlatın
### Windows için:

```mvnw spring-boot:run```


### Mac/Linux için:

```./mvnw spring-boot:run```


### Tarayıcıda Açın:
Adres çubuğuna şunu yazın: ```http://localhost:8080```

## 🛠️ Geliştirme Ortamı Kurulumu (Kodları İncelemek İçin)

Eğer kodları düzenlemek veya IDE üzerinden çalıştırmak isterseniz:

1-IntelliJ IDEA (veya Eclipse/VS Code) kurun.

2-JDK 17'nin yüklü olduğundan emin olun.

3-IntelliJ IDEA'yı açın ve "Open" diyerek projenin klasörünü seçin.

4-Proje açılınca sağ taraftaki Maven panelinden "Reload All Maven Projects" butonuna basın (Bağımlılıkları indirir).

5-SiberAgHaritasiApplication.java dosyasına sağ tıklayıp "Run" diyerek başlatın.

## 🔑 Giriş Bilgileri

Sisteme erişmek için aşağıdaki bilgileri kullanabilirsiniz:

Kullanıcı Adı: user

Şifre: 1234??

## 👨‍💻 Geliştirici

Muhammed Emin Dönmez

GitHub:[Emindonmez](https://github.com/Emindonmez)

Bu proje eğitim amaçlı geliştirilmiştir.


# Spring Book EDD Starter – Microservices Project

Bu proje, **otel rezervasyon yönetimi** için geliştirilmiş, **Spring Boot microservices** ve **event-driven** (Kafka) mimarisi ile çalışan bir sistemdir.

## 🚀 Servisler

- **Auth Service** – Kullanıcı kimlik doğrulama ve JWT üretimi  
- **Hotel Service** – Otel ve oda yönetimi  
- **Reservation Service** – Rezervasyon işlemleri (Kafka üzerinden event publishing)  
- **Notification Service** – Rezervasyon event’lerini dinler ve bildirim simülasyonu yapar  
- **Gateway** – Tüm servisleri tek giriş noktasından yöneten API Gateway  

## 🛠️ Altyapı Servisleri

- **PostgreSQL** – Servis veritabanları  
- **Consul** – Service discovery  
- **Kafka + Zookeeper** – Event streaming  
- **Kafka-UI** – Kafka yönetim arayüzü  

---

## 📂 Docker Compose Yapısı

- `docker-compose.yml` → **Infra** (Postgres, Kafka, Zookeeper, Consul, Kafka-UI)
- `docker-compose.override.yml` → **Tüm microservices**

---

## 🔑 Çalıştırma

### 1️⃣ Sadece altyapı servisleri (DB, Kafka, Consul)

```bash
docker compose -f compose.yml up -d
```

### 2️⃣ Tüm servisleri birlikte (infra + microservices)

```bash
mvn clean install -DskipTests
docker compose -f compose.yml -f compose.override.yml up -d
```

---

## ⚙️ Ortam Değişkenleri

- `POSTGRES_USER` – Varsayılan DB kullanıcısı (`hotel_user`)  
- `POSTGRES_PASSWORD` – Varsayılan DB şifresi (`hotel_pass`)  
- `SPRING_PROFILES_ACTIVE` – Servisler için profil (`docker`)  
- `SPRING_KAFKA_BOOTSTRAP_SERVERS` – Kafka broker adresi (`kafka:9092`)  

---

## 📝 Notlar

- Consul UI: [http://localhost:8500](http://localhost:8500)  
- Kafka UI: [http://localhost:8988](http://localhost:8988)  
- Gateway: [http://localhost:8980](http://localhost:8980)  

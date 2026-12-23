# Portofolio Web Spring Boot

Portofolio pribadi berbasis Spring Boot dengan halaman HTML (Thymeleaf) dan REST API (JSON), data tersimpan di MySQL.

**Nama:** Dini Agustin Simanjuntak
**NIM:** 202515021
**Program Studi:** Teknologi Rekayasa Perangkat Lunak
**Kampus:** Politeknik Kelapa Sawit Citra Widya Edukasi

## Teknologi

- Java 21
- Spring Boot 4.2.1 (Spring Web, Thymeleaf, Validation, Spring Data JPA)
- MySQL (XAMPP) dengan database `portofolio_db`
- Maven
- Bootstrap 5
- HTTPie (pengujian endpoint)

## Cara Menjalankan

1. Pasang Java 17 atau lebih baru (`java -version`).
2. Nyalakan **MySQL** di XAMPP (port 3306). Database `portofolio_db` dibuat otomatis.
3. Clone repositori:
   ```
   git clone https://github.com/diniasima/portofolio-springboot.git
   cd portofolio-springboot
   ```
4. Jalankan aplikasi:
   - Windows: `.\mvnw spring-boot:run`
   - Linux/macOS: `./mvnw spring-boot:run`
5. Buka http://localhost:8080 di browser.

Pengaturan koneksi database ada di `src/main/resources/application.properties` (user `root`, password kosong).

## Daftar Endpoint

| Metode | Endpoint | Fungsi | Status |
|--------|----------|--------|--------|
| GET | / | Halaman HTML portofolio | 200 |
| GET | /api/profile | Data profil | 200 |
| GET | /api/skills | Daftar keahlian | 200 |
| GET | /api/projects | Daftar proyek | 200 |
| GET | /api/projects/{id} | Detail satu proyek | 200 / 404 |
| POST | /api/projects | Menambah proyek | 201 / 400 |
| PUT | /api/projects/{id} | Mengubah proyek | 200 / 404 |
| DELETE | /api/projects/{id} | Menghapus proyek | 204 / 404 |
| POST | /api/contact | Menerima pesan kontak | 201 / 400 |

## Contoh Pengujian dengan HTTPie

```
http GET :8080/api/profile
http GET :8080/api/projects/1
http POST :8080/api/projects judul="Web Semangat Kuliah" deskripsi="Halaman web interaktif" teknologi="Java, Spring Boot"
http PUT :8080/api/projects/1 judul="Personal Portfolio v2" deskripsi="Diperbarui" teknologi="Java, Spring Boot"
http DELETE :8080/api/projects/1
http POST :8080/api/contact nama="Budi" email="budi@gmail.com" pesan="Halo"
http GET :8080/api/projects/999
http POST :8080/api/contact nama="" email="salah" pesan=""
```

## Struktur Proyek

```
src/main/java/com/portofolio/portofolio_web/
├── PortofolioWebApplication.java
├── model/        (Profile, Skill, Project, ContactMessage)
├── repository/   (ProjectRepository, ContactMessageRepository)
├── service/      (PortfolioService)
└── controller/   (PageController, ApiController)
src/main/resources/
├── application.properties
├── templates/index.html
└── static/foto.jpg
```

## Sumber dan Bantuan AI

- Spring Initializr (start.spring.io) dan dokumentasi Spring Boot
- Bootstrap 5 dan Google Fonts (Poppins, Playfair Display) lewat CDN
- Dokumentasi HTTPie (https://httpie.io)
- Bantuan AI (Claude) digunakan sebagai pendamping langkah pengerjaan, penyusunan kode dan tata letak HTML/CSS, integrasi MySQL/JPA, dan pemecahan masalah error.
experimen 1
NotificationService hashCode di OrderService: benar
NotificationService hashCode di UserService: benar
Apakah hashCode nya SAMA? ya


experimen 2
Apakah berhasil start?  tidak
Error message (jika gagal): Execution failed for task ':com.example.springdilab.SpringDiLabApplication.main()'.

Apakah sekarang berhasil?   Ya
Notification type yang terpakai: EMAIL

experimen 3
Apakah berhasil start?  Tidak
Error message: Execution failed for task ':com.example.springdilab.SpringDiLabApplication.main()'.

pertanyaa refleksi
1.Apa yang dilakukan `@SpringBootApplication` saat aplikasi dijalankan?
menyalakan dan mengatur seluruh sistem Spring Boot secara otomatis.
2.Kenapa kita pakai interface `NotificationService` alih-alih langsung pakai `EmailNotificationService`?
agar loose coupling dan lebih fleksibel.
3.Jika kamu punya 100 class Service, apakah kamu perlu wiring manual di `main()` seperti di Week 0? Kenapa?
Spring yang mengatur object creation, bukan kita.
4.Apa yang terjadi jika kamu menaruh sebuah `@Service` class di package `com.other.package` yang berbeda dari main class?
Class tersebut tidak akan discan, Tidak jadi bean, Akan error NoSuchBeanDefinitionException


latihan 2

experimen 1
| **Konfigurasi**     | **Default**                                   | **Dev**                                               | **Prod**                                      |
| ------------------- | --------------------------------------------- | ----------------------------------------------------- | --------------------------------------------- |
| **Port**            | 8080                                          | 8081                                                  | 80 / 443                                      |
| **Greeting prefix** | Hello                                         | Hi Dev                                                | Welcome                                       |
| **Dark mode**       | false                                         | true                                                  | false                                         |
| **Admin email**     | [admin@example.com](mailto:admin@example.com) | [dev-admin@example.com](mailto:dev-admin@example.com) | [admin@company.com](mailto:admin@company.com) |
| **Log level**       | INFO                                          | DEBUG                                                 | WARN / ERROR                                  |

experimen 2
Apakah error?  Ya
Error message: Caused by: org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'appConfigService': Injection of autowired dependencies failed

Nilai maxRetry sekarang:  5

experimen 3
Di DEV, apakah log.debug() tercetak?  Ya
Di PROD, apakah log.debug() tercetak?  Tidak

experimen 5
1.Apa keuntungan menyimpan konfigurasi di `application.properties` dibanding hardcode di Java?
   Fleksibel → tinggal ubah properti tanpa compile ulang kode, Terpisah dari kode → memudahkan maintenance, tim bisa ubah konfigurasi tanpa menyentuh Java, Mudah untuk environment berbeda → DEV, TEST, PROD bisa pakai value berbeda dengan profile.

2.Kenapa profile berguna di dunia kerja nyata? Berikan contoh skenario.
   Profile = set konfigurasi berbeda untuk environment yang berbeda (DEV, TEST, PROD), Keuntungan: kamu bisa pakai database lokal di DEV, database staging di TEST, dan database live di PROD tanpa ubah kode.

   Contoh skenario:
   DEV: spring.datasource.url=jdbc:h2:mem:devdb
   PROD: spring.datasource.url=jdbc:mysql://prod-server:3306/proddb
   Saat profile dev aktif → otomatis pakai database H2, saat profile prod aktif → pakai MySQL.

3.Apa bedanya `logging.level.root=INFO` dan `logging.level.com.example=DEBUG`?
   logging.level.root=INFO → semua log di aplikasi default hanya INFO, WARN, ERROR yang muncul. DEBUG tidak muncul.
   logging.level.com.example=DEBUG → khusus package com.example log levelnya DEBUG, jadi debug log di package itu tetap muncul meski root level INFO.

4.Mengapa di production kita tidak pakai log level DEBUG?
   DEBUG menghasilkan banyak log → bisa bikin log file cepat besar.
   Bisa memperlambat performa karena banyak operasi logging.
   Bisa mengungkap informasi sensitif (misal password, token) → risiko keamanan.
   Di production, biasanya pakai INFO atau WARN supaya log relevan dan aman.

5.Jika ada property yang sama di `application.properties` dan `application-dev.properties`, yang mana yang menang saat profile dev aktif?
   application-dev.properties menang jika profile dev aktif.
   Spring Boot akan override property di application.properties dengan property di file profile khusus (application-{profile}.properties).
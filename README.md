# KuBooking Automation Testing

Repository ini berisi hasil **Functional Automation Testing** menggunakan **Katalon Studio** pada sistem peminjaman ruangan perpustakaan **KuBooking**.

## Modul yang Diuji

### Booking

* **FT-BK-001** → Booking dengan data valid
* **FT-BK-003** → Validasi input booking
* **FT-BK-004** → Validasi slot waktu booking
* **FT-BK-006** → Booking pada hari weekend

### Join Group

* **FT-JG-001** → Join group dengan kode valid
* **FT-JG-002** → Join group invalid
* **FT-JG-003** → Join group expired
* **FT-JG-004** → Join group penuh
* **FT-JG-005** → Join group berhasil

### Cancel Booking

* **FT-CB-001** → Cancel booking saat status pending

## Struktur Project

```text
Test Cases/            # Test case automation
Object Repository/     # Locator element
Test Suites/           # Kumpulan test case
Scripts/               # Script automation
Reports/               # Hasil execution
TestLoginForm.prj      # Project Katalon
```

## Cara Menjalankan

1. Clone repository:

```bash
git clone https://github.com/Dbagustri/KuBooking-Automation-Testing.git
```

2. Buka **Katalon Studio**

3. Open project:

```text
TestLoginForm.prj
```

4. Jalankan test case atau test suite melalui browser **Google Chrome**.

## Author

**Diandra Bagustri**
Politeknik Negeri Jakarta – Teknik Informatika

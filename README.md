# katalon-evan

Project automation testing web untuk [SauceDemo](https://www.saucedemo.com/) menggunakan Katalon Studio.

## Scope

Fitur yang dicakup:

- Login
- Sort product berdasarkan harga termurah ke termahal
- Sort product berdasarkan harga termahal ke termurah
- Add product to cart
- Checkout

## Struktur Folder

```text
Keywords/
  config/
  pages/
  utils/
Object Repository/
  Cart/
  Checkout/
  Inventory/
  Login/
Scripts/
  Cart/
  Checkout/
  Login/
  Sort/
Test Cases/
  Cart/
  Checkout/
  Login/
  Sort/
Test Suites/
Data Files/
```

## Test Suites

- `TS_Login`
- `TS_Sort`
- `TS_Cart`
- `TS_Checkout`
- `TS_Regression`

## Total Scenario

Project ini mencakup minimal 31 scenario test:

1. Login valid dengan `standard_user`
2. Login gagal dengan username tidak valid
3. Login gagal dengan password tidak valid
4. Login gagal ketika username dan password kosong
5. Login gagal ketika password kosong
6. Login gagal ketika username kosong
7. Login gagal untuk `locked_out_user`
8. Login gagal dengan username format tidak sesuai
9. Logout setelah login berhasil
10. Sort harga low to high
11. Sort harga high to low
12. Sort low to high tetap konsisten setelah buka detail product
13. Sort high to low tidak menghilangkan cart badge
14. Add 1 product ke cart via DDT
15. Add 2 products ke cart via DDT
16. Add 3 products ke cart via DDT
17. Add kombinasi high value products ke cart via DDT
18. Add semua product yang disiapkan ke cart via DDT
19. Add single product dan validasi cart
20. Remove product dari cart
21. Continue shopping dari halaman cart
22. Checkout sukses dengan 1 product
23. Checkout multi product data row 1
24. Checkout multi product data row 2
25. Checkout multi product data row 3
26. Checkout multi product data row 4
27. Checkout gagal karena first name kosong
28. Checkout gagal karena last name kosong
29. Checkout gagal karena postal code kosong
30. Cancel dari checkout information kembali ke cart
31. Checkout overview menampilkan item yang dipilih

## Data Driven Test

DDT diterapkan pada:

- `Test Cases/Cart/TC_AddToCart_DDT`
- `Test Cases/Checkout/TC_Checkout_MultiProduct_DDT`
- `Test Cases/Login/TC_Login_Negative_DDT`

Sumber data:

- `Data Files/AddToCartProducts.dat`
- `Data Files/CheckoutProducts.dat`
- `Data Files/LoginNegativeData.dat`

## Cara Menjalankan

1. Buka project ini di Katalon Studio.
2. Jalankan suite per fitur sesuai kebutuhan.
3. Untuk regresi utama, jalankan `Test Suites/TS_Regression`.

## SIT Report Otomatis

Setiap test case selesai dijalankan, project akan otomatis membuat SIT report pada folder report run aktif:

- `Reports/<timestamp>/<suite>/<timestamp>/SIT/SIT_Report.csv`
- `Reports/<timestamp>/<suite>/<timestamp>/SIT/SIT_Report.md`
- `Reports/<timestamp>/<suite>/<timestamp>/SIT/SIT_Summary.md`

Isi laporan per test case mencakup:

- waktu eksekusi
- nama test suite
- ID test case
- status test
- durasi eksekusi
- message/error hasil eksekusi

File `SIT_Report.csv` disiapkan agar mudah di-copy ke Google Spreadsheet SIT.

## SIT Spreadsheet

- Google Spreadsheet SIT:
  [SIT Report Spreadsheet](https://docs.google.com/spreadsheets/d/1WpOkIVpY8mKGq78zX8r4_7jWyl-eBopVCcbHd5lLV9g/edit?usp=sharing)

Link ini juga sudah dicantumkan otomatis di file `SIT_Report.md` dan `SIT_Summary.md` setiap selesai execution.

## Catatan

- Test menggunakan website public SauceDemo.
- Keyword reusable dipisahkan per area supaya script test case lebih bersih.
- Object locator utama disimpan di `Object Repository`, sedangkan locator dinamis dibangun lewat helper `TestObjectFactory`.

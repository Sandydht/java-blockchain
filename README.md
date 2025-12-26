# Blockchain
Blockchain adalah teknologi yang mengubah cara kita bertransaksi dan menyimpan data di internet. Bayangkan sebuah **buku kas digital** yang mencatat semua transaksi, namun buku ini tidak disimpan oleh satu bank atau perusahaan saja, melainkan di gandakan ke ribuan komputer di seluruh dunia.

## Bagaimana Cara Kerjanya ?
Nama **"Blockchain"** berasal dari dua kata: **Block** (Blok) dan **Chain** (Rantai).
- **Block**: Berisi data (seperti catatan pengiriman uang). Setiap blok memiliki **"sidik jari"** unik yang disebut **Hash**.
- **Chain**: Blok-Blok ini saling terhubung secara kronologis. Setiap blok baru selalu mencatat hash dari blok sebelumnya.
```mermaid
flowchart
    A["Blockchain"]
    B["Transaction"]
    C["Pending Transactions"]
    D["Verification"]
    E["Network Nodes"]
    F["Consensus"]
    G["Valid Transactions"]
    H["Added to Block"]
    I["Blockchain"]
    J["Secured With Cryptography"]
    K["Hash"]
    
    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G --> H
    H --> I
    I --> J
    J --> K
```
Jika seorang mencoba mengubah data di satu blok, maka hash-nya akan berubah. Karena blok berikutnya masih mencatat hash yang lama, oleh sebab itu rantainya akan terputus dan sistem akan langsung mendeteksi kecurangan tersebut. Inilah yang membuatnya sangat aman.

## Karakteristik Utama Blockchain
Apa yang membuat blockchain berbeda dari database biasa ?
| Fitur | Penjelasan |
|-------|------------|
| Desentralisasi | Tidak ada otoritas tunggal (seperti bank pusat). Data dikelola bersama oleh jaringan komputer (node) |
| Transparansi | Semua orang di jaringan dapar melihat riwayat transaksi, namun identitas asli pengguna tetap tersembunyi (anonimitas terbatas). |
| Immutability | Sekali data ditulis ke dalam blockchain, data tersebut hampir mustahil untuk dihapus atau diubah. |
| Keamanan Tinggi | Menggunakan kriptografi canggih untuk melindungi data dari peretasan. |

## Manfaat di Luar Kripto
Meskipun terkenal karena Bitcoin, blockchain memiliki kegunaan luas di berbagai industri:
- **Keuangan**: Transfer uang internasional yang lebih cepat dan murah tanpa perantara.
- **Logistik**: Melacak perjalanan barang dari pabrik hingga ke tangan konsumen dengan akurat.
- **Kesehatan**: Menyimpan rekam medis pasien secara aman dan terintegrasi antar rumah sakit.
- **Voting Elektronik**: Mencegah manipulasi suara dalam pemilihan umum karena datanya tidak bisa diubah.

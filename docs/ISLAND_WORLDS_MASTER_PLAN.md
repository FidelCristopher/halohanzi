# HaloHanzi — Master Plan Peta Kepulauan Dunia Progresif (275 Bab = 275 Pulau Unik)

> **Status Dokumen**: Tahap 1 Selesai (Bagian A: Arsitektur UI & 6 Era + Bagian B: 105 Pulau Unik HSK 1–4). Bagian C (170 Pulau Unik HSK 5–6, Bab 106–275) menunggu finalisasi daftar bab dari `dev1`.
> **Prinsip Utama**: *Zero Repetitive Worlds* — setiap bab dari Bab 1 hingga Bab 275 memiliki pulau/dunia yang unik, tematik, dan berprogresi secara epik dari Alam Liar Murni menuju Puncak Dunia Kosmik.

---

## BAGIAN A — KONSEP ARSITEKTUR UI KEPULAUAN HALOHANZI & PETA EVOLUSI 6 ERA

### 1. Visi Visual & Sintesis Layout Peta Kepulauan
Berdasarkan eksplorasi 3 konsep visual antarmuka peta kepulauan, Learning Path HaloHanzi bertransformasi dari latar vertikal satu warna menjadi **Peta Kepulauan Vertikal Berkesinambungan (*Continuous Vertical Archipelago Map*)**:

1. **Komposisi Pulau Top-Down Semi-Isometrik (2.5D)**:
   - Setiap bab direpresentasikan sebagai **1 Pulau Tematik Utuh** dengan siluet organik unik (kontur pantai/tebing berlapis 2.5D, tepian air/awan/nebula, jalan setapak berliku, dan 3–5 landmark mini yang menghidupkan tema kosakata bab tersebut).
   - Di antara pulau satu dan pulau berikutnya terdapat **Medium Pemisah Dinamis** sesuai era:
     - **HSK 1–2**: Selat biru toska jernih, buih ombak lembut, sungai berarus, dan **jembatan papan kayu / jembatan batu alam**.
     - **HSK 3**: Kanal dinasti kuno, lautan pasir keemasan, jembatan batu melengkung bergaya klasik, & gerbang lengkung.
     - **HSK 4**: Selat dermaga, kanal kota batu, **jembatan angkat roda gigi tembaga**, rel kereta uap melayang, & tambatan balon udara.
     - **HSK 5**: Teluk neon reflektif, jalan layang kaca surya, **jembatan cahaya holografik**, & lintasan maglev.
     - **HSK 6**: Lautan awan emas, kabut aurora, sungai bintang, & **jembatan pelangi / portal konstelasi**.

2. **Anatomi 1 Pulau Bab (Vertikal Scrollable)**:
   - **Header Pulau (Floating Chapter Banner)**:
     - Mengadopsi warna dominan pulau aktif (dinamis mengikuti bab yang sedang berada di viewport!), menampilkan Nomor Bab, Nama Pulau Unik, Judul Materi, serta tombol panduan bab.
   - **Jalan Setapak Berliku (*Winding Island Trail*)**:
     - Menghubungkan 7–9 node stage di atas kontur daratan pulau dengan gaya jalan menyesuaikan bioma (pasir krem, batu setapak purba, jalan bata kuno, rel tembaga, jalur neon bercahaya, hingga jalan batu giok/bintang).
   - **Gaya Node Stage Dinamis (3D Tactile Coins & Badges)**:
     - **Node Selesai**: Koin 3D solid dengan warna aksen pulau + tanda centang/mahkota kecil.
     - **Node Aktif (`Mulai`)**: Dikelilingi halo cahaya lembut + callout pill `"Mulai"` berbingkai warna aksen pulau.
     - **Node Terkunci**: Koin batu/logam netral sesuai tekstur era pulau (batu abu di HSK 1–2, perunggu redup di HSK 3–4, kaca gelap di HSK 5, kristal buram di HSK 6).
     - **Node Checkpoint Peti Harta**: Peti harta/artefak khas era pulau (peti kayu tropis -> peti batu ukir -> peti perunggu klasik -> brankas tembaga uap -> kapsul data neon -> peti giok surgawi).

3. **Palet Warna & Transisi Viewport Dinamis**:
   - Saat pengguna menggulir dari satu pulau ke pulau berikutnya, latar medium (laut/langit/awan/ruang angkasa), warna aksen Top Bar pill, dan indikator aktif bottom navbar berinterpolasi halus (`lerp`) mengikuti palet pulau yang sedang fokus di layar.

4. **Arsitektur Teknis Ringan & 60fps (*Hybrid Biome Engine*)**:
   - Agar 275 pulau unik tetap super ringan di APK dan berjalan mulus 60fps di Android:
     - **Layer 1 (Procedural Canvas Terrain & Medium)**: Bentuk pulau, garis pantai/tebing, riak air/awan/bintang, dan jalan setapak digambar secara prosedural dengan *deterministic seed* per `unitNumber` + palet warna spesifik bab.
     - **Layer 2 (Modular Landmark & Prop Stamps)**: Pustaka vektor/WebP modular per era (pohon, rumah kayu, megalit, piramida, roda gigi, balon udara, gedung neon, naga awan, dll.) disusun dalam komposisi koordinat unik di sekeliling jalur stage tiap pulau.
     - **Layer 3 (Ambient Motion Particles)**: Partikel ringan opsional (riak air, daun jatuh, butir pasir, uap hangat, hujan neon tipis, atau kerlip bintang).

---

### 2. Peta Evolusi 6 Era Besar HaloHanzi (HSK 1 – HSK 6 | 275 Bab)

| Tingkat | Rentang Bab | Total Pulau | Nama Era Besar | Nuansa Visual, Medium & Progresi Dunia |
| :--- | :--- | :---: | :--- | :--- |
| **HSK 1** | Bab 1 – 16 | **16 Pulau** | **Era I: Alam Liar Murni & Fajar Peradaban** | Padang rumput segar, hutan bambu, pantai tropis, sungai jernih, perbukitan bunga, hingga pemukiman kayu pertama. Medium: laut toska cerah & sungai biru. |
| **HSK 2** | Bab 17 – 30 | **14 Pulau** | **Era II: Peradaban Purba & Megalitikum** | Gua lukisan purba, savana prasejarah, lingkaran batu megalit, rawa pakis raksasa, lembah fosil, & bengkel perunggu perdana. Medium: sungai purba & laguna zamrud. |
| **HSK 3** | Bab 31 – 55 | **25 Pulau** | **Era III: Peradaban Kuno & Keajaiban Klasik** | Gurun piramida & Sphinx, oase Jalur Sutra, kota dinasti kuno, kuil puncak berkabut, taman gantung, pelabuhan layar kuno, & benteng tembok batu. Medium: samudra safir & lautan pasir emas. |
| **HSK 4** | Bab 56 – 105 | **50 Pulau** | **Era IV: Maritim, Renaisans, Industri & Steampunk** | Pelabuhan galleon, kota kanal batu, menara jam raksasa, bengkel roda gigi kuningan, kota uap Steampunk, pulau balon udara Zeppelin, stasiun kereta awan, & observatorium astronomi. Medium: laut biru tua, kanal, & lautan awan uap keemasan. |
| **HSK 5** | Bab 106 – 185 | **80 Pulau** | **Era V: Metropolis Modern, Eko-Futuristik & Cyberpunk Sci-Fi** | Kota neon hujan, pulau taman vertikal surya, kubah bawah laut, gurun panel surya, menara hologram, pulau kristal kuantum, & pelabuhan orbit antariksa. Medium: teluk neon, lautan kaca surya, & atmosfer orbit. |
| **HSK 6** | Bab 186 – 275 | **90 Pulau** | **Era VI: Fantasi Tinggi, Mitologi, Surgawi & Kosmik** | Pulau melayang di atas awan, hutan bioluminesensi, kerajaan naga langit, kota jam pasir waktu, benteng aurora kutub, perpustakaan bintang, istana giok surgawi, nebula takdir, hingga Puncak Kosmik. Medium: lautan awan emas, aurora, & ruang galaksi. |

---

## BAGIAN B — DAFTAR LENGKAP 105 PULAU UNIK HSK 1–4 (BAB 1 – BAB 105)

### HSK 1 — Era I: Alam Liar Murni & Fajar Peradaban (Bab 1 – Bab 16)

| Bab | Judul Bab | Era / Bioma | Nama Pulau Unik | Palet Warna Dominan (Daratan / Medium / Aksen) | Elemen Visual & Landmark Khas |
| :---: | :--- | :--- | :--- | :--- | :--- |
| **1** | Membuat teman baru | Padang Rumput Fajar | **Pulau Tunas Sapa** | `#7ED957` / `#38BDF8` / `#FACC15` | Padang rumput hijau muda, 2 gubuk sambutan kayu kecil, bendera selamat datang, & jembatan kayu perdana |
| **2** | Angka & Waktu | Lembah Jam Matahari | **Pulau Batu Surya** | `#9BE564` / `#4CC9F0` / `#FB923C` | Batu jam matahari di puncak bukit, bunga dandelion kuning, & jalan setapak batu bulat teratur |
| **3** | Angka & Kuantitas | Kebun Buah Alam | **Pulau Panen Kerikil** | `#84CC16` / `#34B3F1` / `#F59E0B` | Pohon apel & jeruk berbuah lebat, keranjang anyaman bambu, tumpukan kerikil hitung di tepi pantai |
| **4** | Waktu & Kalender | Bukit Empat Angin | **Pulau Pasang Bulan** | `#65C18C` / `#2D9CDB` / `#FDE047` | Mercusuar kayu mini penanda pasang surut, lingkaran batu fase bulan, & pohon pinus pantai |
| **5** | Aktivitas Harian | Lembah Pagi Cerah | **Pulau Embun Fajar** | `#88D498` / `#56CFE1` / `#FF9F1C` | Pondok kayu berasap cerobong hangat, jemuran kain warna pastel, sumur batu, & ayam berkokok di pagar |
| **6** | Keluarga & Rumah | Hutan Teduh Keluarga | **Pulau Teras Cemara** | `#68B984` / `#48CAE4` / `#E07A5F` | Rumah panggung kayu beratap jerami hangat, api unggun keluarga, ayunan pohon, & kebun bunga depan rumah |
| **7** | Makanan & Kuliner | Ladang Rempah & Padi | **Pulau Sawah Terasering** | `#A3E635` / `#38BDF8` / `#EF4444` | Sawah terasering hijau bertingkat, kincir air bambu, tungku masak batu luar ruang, & lentera merah mungil |
| **8** | Belanja & Uang | Teluk Barter Pantai | **Pulau Dermaga Kerang** | `#FDE68A` / `#0EA5E9` / `#F97316` | Pantai pasir emas cerah, tenda pasar kain garis-garis, perahu layar kayu kecil, & tumpukan kerang mutiara |
| **9** | Posisi & Lokasi | Dataran Kompas Alam | **Pulau Menara Arah** | `#74C69D` / `#3A86FF` / `#FFBE0B` | Menara pandang kayu bertingkat, papan penunjuk arah empat penjuru, batu petunjuk jalan, & jembatan gantung tali |
| **10** | Transportasi & Jalan | Kepulauan Sungai Berliku | **Pulau Rakit Arus** | `#52B788` / `#00B4D8` / `#FB8500` | Rakit bambu di sungai jernih, jembatan lengkung kayu panjang, jalan setapak kerikil putih, & dermaga kecil |
| **11** | Pendidikan & Kampus | Hutan Bambu Tenang | **Pulau Pendopo Bambu** | `#70E000` / `#4EA8DE` / `#3B82F6` | Rumpun bambu tinggi melambai, pendopo belajar beratap daun palem, meja batu tulis, & kolam teratai |
| **12** | Kantor & Dunia Kerja | Lembah Pengrajin Kayu | **Pulau Bengkel Ranting** | `#95D5B2` / `#4895EF` / `#D97706` | Balai pertemuan kayu desa, kincir angin kayu berputar, tumpukan balok kayu rapi, & lonceng tugas desa |
| **13** | Cuaca & Iklim | Puncak Kabut & Hujan | **Pulau Awan Pelangi** | `#A7F3D0` / `#60A5FA` / `#38BDF8` | Pelangi melengkung di atas air terjun kecil, baling-baling angin, awan kapas lembut, & payung daun talas |
| **14** | Hobi & Hiburan | Padang Bunga & Satwa | **Pulau Kicau Kembang** | `#BEF264` / `#22D3EE` / `#EC4899` | Padang bunga liar merah muda-kuning, panggung kayu akustik kecil, rumah burung, & anak kucing-anjing bermain |
| **15** | Komunikasi & Etiket | Teluk Lentera Senja | **Pulau Lonceng Angin** | `#86EFAC` / `#38BDF8` / `#F43F5E` | Gerbang kayu dihiasi lonceng angin bambu, burung merpati pos di menara kayu, & dermaga persahabatan |
| **16** | Kesehatan & Sintesis | Mata Air Herbal Alami | **Pulau Mata Air Zamrud** | `#34D399` / `#06B6D4` / `#10B981` | Kolam mata air panas beruap segar, kebun tanaman obat herbal, gerbang kelulusan bunga, & pohon kehidupan besar |

---

### HSK 2 — Era II: Peradaban Purba & Megalitikum (Bab 17 – Bab 30)

| Bab | Judul Bab | Era / Bioma | Nama Pulau Unik | Palet Warna Dominan (Daratan / Medium / Aksen) | Elemen Visual & Landmark Khas |
| :---: | :--- | :--- | :--- | :--- | :--- |
| **17** | Keluarga Besar & Kerabat | Lembah Klan Purba | **Pulau Lingkar Api** | `#C2A878` / `#2A9D8F` / `#E76F51` | Lingkaran tenda kulit purba, totem batu leluhur berukir, api unggun besar di tengah, & pohon beringin tua |
| **18** | Warna, Pakaian & Fisik | Tebing Pigmen Mineral | **Pulau Gua Oker** | `#D4A373` / `#3D9970` / `#E63946` | Mulut gua berlukisan dinding purba warna oker-terakota, rak jemuran kain tenun kulit, & tebing batu berlapis |
| **19** | Kuliner & Restoran | Lembah Perapian Batu | **Pulau Tungku Purba** | `#B5C99A` / `#2B9348` / `#F77F00` | Tungku panggang batu raksasa, rak ikan asap di tepi sungai, guci tanah liat besar, & pohon palem purba |
| **20** | Tata Ruang & Posisi | Dataran Monolit Batu | **Pulau Gerbang Dolmen** | `#A3B18A` / `#219EBC` / `#FFB703` | Susunan batu dolmen & menhir berdiri tegak, labirin batu mini penunjuk ruang, & lumut hijau tua |
| **21** | Pergerakan & Arah Gerak | Ngarai Jembatan Batu | **Pulau Jurang Pakis** | `#7F9F80` / `#1D8A99` / `#FB8500` | Jembatan batu alam melintasi jurang dangkal, tumbuhan pakis purba raksasa, & jejak kaki ukiran di batu |
| **22** | Transportasi & Rute | Savana Roda Kayu | **Pulau Lintasan Savana** | `#E9C46A` / `#2A9D8F` / `#D62828` | Padang savana keemasan, pedati roda kayu purba pertama, pohon akasia payung, & patok jalan batu |
| **23** | Wisata & Luar Negeri | Teluk Perahu Lesung | **Pulau Layar Perdana** | `#DDA15E` / `#0077B6` / `#F4A261` | Perahu lesung bercadik di pantai karang, menara suar batu api, peta bintang di atas lempeng batu |
| **24** | Kampus & Ujian | Teras Prasasti Batu | **Pulau Tablet Tanah Liat** | `#BC9F8B` / `#3A7CA5` / `#E9C46A` | Papan batu ukiran piktogram purba, amfiteater batu melingkar, tiang batu obelisk kecil, & lumut emas |
| **25** | Olahraga & Kebugaran | Arena Padang Batu | **Pulau Gelanggang Batu** | `#90A955` / `#4EA8DE` / `#F94144` | Arena lari melingkar dari batu pipih, batu angkat beban purba, air terjun tebing, & bendera kulit berwarna |
| **26** | Gejala Sakit & Pemulihan | Rawa Herbal & Uap | **Pulau Rawa Teratai Purba** | `#6B9080` / `#2D6A4F` / `#A7C957` | Kolam uap herbal alami, jembatan kayu rawa, lesung batu penumbuk daun obat, & pakis raksasa |
| **27** | Hobi, Alam & Internet | Lembah Gema & Fosil | **Pulau Gema Fosil** | `#A4AC86` / `#4895EF` / `#F3722C` | Fosil cangkang spiral raksasa di tebing, genderang kayu & seruling tulang, burung purba warna cerah |
| **28** | Komparasi & Waktu | Bukit Timbangan Batu | **Pulau Monolit Keseimbangan** | `#C9ADA7` / `#4A6FA5` / `#F2CC8F` | Batu penyeimbang raksasa bertumpuk alami, jam pasir tanah liat, & teras batu bertingkat simetris |
| **29** | Logika & Etiket | Lingkaran Musyawarah | **Pulau Batu Tetua** | `#8D99AE` / `#2B7A78` / `#F4A261` | Lingkaran batu megalit tempat musyawarah, obor batu menyala hangat, & gerbang simbol perdamaian |
| **30** | Grand Sintesis HSK 2 | Benteng Perunggu Pertama | **Pulau Tungku Perunggu** | `#B08968` / `#1B4965` / `#E09F3E` | Tungku peleburan perunggu perdana berpendar emas, lonceng perunggu kuno besar, & gerbang megalit megah |

---

### HSK 3 — Era III: Peradaban Kuno & Keajaiban Klasik (Bab 31 – Bab 55)

| Bab | Judul Bab | Era / Bioma | Nama Pulau Unik | Palet Warna Dominan (Daratan / Medium / Aksen) | Elemen Visual & Landmark Khas |
| :---: | :--- | :--- | :--- | :--- | :--- |
| **31** | Keluarga & Relasi Sosial | Desa Halaman Klasik | **Pulau Siheyuan Merah** | `#D4A373` / `#2A6F97` / `#C1121F` | Rumah halaman klasik beratap genteng melengkung, gerbang bulan bundar (*moon gate*), & lentera merah pernikahan |
| **32** | Ciri Fisik & Anggota Tubuh | Lembah Patung Klasik | **Pulau Pahat Marmer** | `#E5D4CE` / `#3D5A80` / `#E07A5F` | Patung figur klasik terakota & marmer putih, pilar kuil berukir, & cermin perunggu di taman batu |
| **33** | Busana & Kebersihan Diri | Kampung Tenun Sutra | **Pulau Bengkel Sutra** | `#E9D8A6` / `#0A9396` / `#AE2012` | Rak jemuran kain sutra warna merah-emas-biru berkibar, pemandian batu air hangat, & pohon murbei |
| **34** | Kuliner & Cita Rasa | Pasar Kuliner Dinasti | **Pulau Paviliun Teh** | `#DDB892` / `#1D6F72` / `#D62828` | Kedai teh bertingkat kayu ukir, teko raksasa hiasan taman, jembatan batu di atas kolam koi, & uap hangat |
| **35** | Rumah Tangga & Perabotan | Taman Keramik Kuno | **Pulau Istana Porselen** | `#EDF2F4` / `#1E6091` / `#2B59C3` | Menara keramik putih-biru klasik, taman batu bonsai, guci porselen hias, & pagar kayu berukir |
| **36** | Gedung & Fasilitas Publik | Kota Tembok Kuno | **Pulau Gerbang Tembok** | `#C8B6A6` / `#274C77` / `#BC4749` | Gerbang kota bertingkat dari batu bata abu-abu, menara jaga sudut, taman kota kuno, & jembatan parit batu |
| **37** | Arah Mata Angin & Kota | Gurun Piramida & Sphinx | **Pulau Gurun Sphinx** | `#F4D35E` / `#1D4E89` / `#EE964B` | Piramida batu pasir keemasan, patung Sphinx penjaga, obelisk kompas gurun, & kaktus-palem oase |
| **38** | Transportasi & Mobilitas Kota | Jalur Sutra Kafilah | **Pulau Kafilah Jalur Sutra** | `#E6B86A` / `#287271` / `#CA6702` | Karavan unta & kereta kuda berkanopi, gerbang pos dagang gurun, menara suar batu bata, & jalan batu panjang |
| **39** | Pariwisata & Dokumentasi | Pelabuhan Layar Kuno | **Pulau Bandar Jung** | `#D9AE94` / `#005F73` / `#EE9B00` | Kapal layar jung kayu klasik berlayar merah-krem, mercusuar batu kuno, dermaga pabean, & peti harta dagang |
| **40** | Kehidupan Sekolah & Akademik | Akademi Kekaisaran | **Pulau Akademi Gulungan** | `#E9EDC9` / `#3A5A40` / `#BC6C25` | Balai akademi klasik beratap hijau zamrud, gulungan bambu raksasa, lonceng ujian batu, & pohon ginkgo emas |
| **41** | Kemahiran Bahasa Mandarin | Taman Kaligrafi Kuno | **Pulau Tinta & Kuas** | `#F2E8CF` / `#2F3E46` / `#386641` | Paviliun kaligrafi di tengah kolam tinta jernih, batu prasasti ukiran kuas, jembatan zig-zag, & pohon willow |
| **42** | Dunia Kerja & Kantor | Balai Kementerian Kuno | **Pulau Balai Segel Giok** | `#D5BDAF` / `#3D405B` / `#C9184A` | Balai pemerintahan klasik berkolom merah, stempel giok hiasan, tangga batu berukir naga, & lentera istana |
| **43** | Internet & Digital | Menara Api & Merpati Pos | **Pulau Menara Suar** | `#C9ADA7` / `#22223B` / `#F77F00` | Deretan menara suar sinyal api di puncak bukit, rumah merpati pos kuno, & genderang penyampai berita |
| **44** | Pasar, Belanja & Pembayaran | Bazar Koin Emas Kuno | **Pulau Bazar Koin Lubang** | `#F3D58D` / `#2A6F97` / `#BB3E03` | Pasar kuno ramai berpayung kain, gerbang koin tembaga berlubang persegi, timbangan pasar klasik, & kapal dagang |
| **45** | Kesehatan Tubuh & Rumah Sakit | Lembah Tabib Klasik | **Pulau Paviliun Tabib** | `#B7E4C7` / `#2D6A4F` / `#40916C` | Paviliun tabib beratap lengkung, laci herbal kayu kuno, kebun ginseng bertingkat, & kolam mata air jernih |
| **46** | Olahraga & Kompetisi Atletik | Koloseum & Arena Panah | **Pulau Arena Koloseum** | `#E0C097` / `#1D3557` / `#E63946` | Amfiteater lengkung batu klasik, lapangan panahan & balap kereta, panji-panji berkibar, & obor kemenangan |
| **47** | Seni Musik & Hiburan Budaya | Panggung Opera Klasik | **Pulau Panggung Lentera** | `#F6BD60` / `#3D348B` / `#D90429` | Panggung opera kayu berornamen emas-merah, lonceng musik kuno (*bianzhong*), lentera gantung, & kolam cermin |
| **48** | Satwa Liar & Ekologi Alam | Taman Gantung & Panda | **Pulau Taman Gantung** | `#80ED99` / `#22577A` / `#57CC99` | Teras taman gantung bertingkat dengan air terjun, hutan bambu tempat panda raksasa, & paviliun pengamat alam |
| **49** | Fenomena Cuaca & Empat Musim | Lembah Empat Kuil Musim | **Pulau Empat Musim** | `#BDE0FE` / `#457B9D` / `#FFAFCC` | 4 sudut pulau kontras: sakura semi (pink), teratai panas (hijau), maple gugur (oranye), & paviliun salju (putih) |
| **50** | Waktu Kronologis & Sejarah | Lembah Dinasti & Kronik | **Pulau Obelisk Sejarah** | `#D8C3A5` / `#3D5A80` / `#E85A4F` | Reruntuhan pilar sejarah terawat, jam air klasik (*clepsydra*), arsip gulungan batu, & pohon zaitun tua |
| **51** | Emosi Batin & Suasana Hati | Taman Zen & Danau Cermin | **Pulau Kolam Teratai** | `#CDB4DB` / `#4A4E69` / `#FF8FAB` | Danau cermin tenang berteratai mekar, jembatan merah melengkung, taman pasir zen berpola, & lampion air |
| **52** | Pola Kalimat 把 & 被 | Bengkel Tempa Klasik | **Pulau Kincir Tempa** | `#C9A27E` / `#2B4162` / `#E07A5F` | Kincir air raksasa penggerak palu tempa, saluran irigasi batu bertingkat, & bengkel kerajinan logam klasik |
| **53** | Komparasi & Kalimat Majemuk | Pulau Jembatan Kembar | **Pulau Dua Menara** | `#E2CFC4` / `#335C67` / `#E09F3E` | Dua menara pagoda kembar terhubung jembatan lengkung batu, taman simetris, & timbangan keadilan klasik |
| **54** | Modalitas & Derajat Kepastian | Kuil Puncak Berkabut | **Pulau Kuil Awan** | `#CBD5E1` / `#334155` / `#F59E0B` | Tangga batu berliku menembus kabut tipis menuju kuil puncak gunung, lonceng perunggu agung, & pinus tebing |
| **55** | Grand Sintesis HSK 3 | Ibu Kota Keajaiban Klasik | **Pulau Benteng Tembok Agung** | `#E6CCB2` / `#1D3557` / `#D62828` | Tembok benteng batu meliuk di puncak bukit, istana megah beratap emas-merah, gerbang kejayaan HSK 3 |

---

### HSK 4 — Era IV: Maritim, Renaisans, Revolusi Industri & Steampunk (Bab 56 – Bab 105)

| Bab | Judul Bab | Era / Bioma | Nama Pulau Unik | Palet Warna Dominan (Daratan / Medium / Aksen) | Elemen Visual & Landmark Khas |
| :---: | :--- | :--- | :--- | :--- | :--- |
| **56** | Cinta & Relasi Dekat | Kota Kanal Renaisans | **Pulau Kanal Gondola** | `#F2D0A4` / `#1E6091` / `#E63946` | Kanal batu berkelok, perahu gondola kayu, jembatan lengkung berhiaskan bunga mawar, & balkon rumah batu pastel |
| **57** | Etika Sosial & Pergaulan | Plaza Dansa & Istana | **Pulau Balai Dansa** | `#F3E5D8` / `#2B4570` / `#C9A227` | Alun-alun batu mozaik, air mancur marmer klasik, lampu jalan besi tempa, & paviliun jamuan teh sore |
| **58** | Emosi & Psikologi Batin | Taman Labirin Renaisans | **Pulau Labirin Pagar** | `#7FB069` / `#2C5530` / `#E6AA68` | Taman labirin semak rapi bergaya Renaisans, rumah kaca botani berkubah besi, & bangku taman tenang |
| **59** | Karakter & Sikap Pribadi | Mercusuar Karang Teguh | **Pulau Mercusuar Baja** | `#B8B8AA` / `#1B4965` / `#F4A261` | Mercusuar batu-besi tinggi dengan lensa kristal berputar, tebing karang kokoh, & bendera pelaut berkibar |
| **60** | Komunikasi & Diskusi | Alun-Alun Kafe & Debat | **Pulau Rotunda Kafe** | `#E8D5B7` / `#3D5A80` / `#D95D39` | Gedung rotunda berkubah tembaga hijau, meja kafe teras batu, panggung orasi terbuka, & tiang jam jalan |
| **61** | Kampus, Jurusan & Gelar | Pulau Universitas Klasik | **Pulau Menara Kampus** | `#D9C5B2` / `#274C77` / `#8D2B2B` | Menara lonceng universitas bata merah, perpustakaan berkubah kaca, halaman rumput persegi, & jembatan lengkung |
| **62** | Penelitian, Ujian & Prestasi | Observatorium Astronomi | **Pulau Kubah Teleskop** | `#C7D3DD` / `#1D2D44` / `#E9C46A` | Kubah observatorium kuningan terbuka dengan teleskop raksasa, bola armillary emas, & tangga spiral batu |
| **63** | Membaca, Menulis & Literasi | Kota Percetakan Pertama | **Pulau Mesin Cetak** | `#E6D5C3` / `#354F52` / `#BC6C25` | Bengkel percetakan bata tua, menara rak buku bertingkat, gulungan kertas, & papan nama kayu ukir |
| **64** | Keterampilan & Pertumbuhan | Galangan Pengrajin Ahli | **Pulau Bengkel Jam** | `#D4B996` / `#2B4162` / `#D4AF37` | Bengkel pembuat jam mekanik, roda gigi kuningan di fasad dinding, kincir angin modern, & rumah pengrajin |
| **65** | Pengetahuan & Kebijaksanaan | Perpustakaan Samudra | **Pulau Kubah Ensiklopedia** | `#DCE1DE` / `#216869` / `#C89B3C` | Gedung perpustakaan bundar di tengah danau, jembatan pilar simetris, bola dunia perunggu besar |
| **66** | Rekrutmen & Awal Karier | Dermaga Pelaut & Guild | **Pulau Balai Serikat** | `#D8C3A5` / `#1F4E5F` / `#C85A17` | Gedung balai serikat dagang berjam besar, papan pengumuman kayu, dermaga kapal uap awal |
| **67** | Tugas Kantor & Kolaborasi | Distrik Telegraf & Pos | **Pulau Stasiun Telegraf** | `#C9B7A2` / `#2E4057` / `#D1495B` | Menara kabel telegraf awal, kantor pos bata bergaya kolonial, tabung pesan pneumatik tembaga |
| **68** | Manajemen & Kepemimpinan | Benteng Laksamana | **Pulau Menara Komando** | `#B5B2A8` / `#1D3557` / `#B5832D` | Gedung balai kota berkubah tembaga, peta meja komando maritim, meriam hias pelabuhan, & alun-alun rapi |
| **69** | Kinerja & Profesionalisme | Menara Jam Raksasa | **Pulau Menara Kronometer** | `#D2B48C` / `#264653` / `#E9C46A` | Menara jam raksasa empat sisi berlapis emas-kuningan, roda gigi raksasa berputar presisi, & jembatan besi |
| **70** | Profesi & Layanan Publik | Kota Pelabuhan Ramai | **Pulau Dermaga Galleon** | `#DFC7A7` / `#1B4965` / `#E76F51` | Kapal layar galleon bertiang tiga bersandar, derek kayu pelabuhan, deretan rumah toko warna-warni |
| **71** | Belanja & Transaksi Konsumen | Arkade Kaca Victoria | **Pulau Galeri Kaca** | `#EFE5DC` / `#3A606E` / `#D4A373` | Lorong belanja beratap lengkung kaca & besi tempa, etalase lampu hangat, & gerobak dagang klasik |
| **72** | Keuangan, Bank & Anggaran | Benteng Emas & Brankas | **Pulau Gedung Perbendaharaan** | `#D6CCC2` / `#22333B` / `#D4AF37` | Gedung bank berkolom megah, pintu brankas roda baja hiasan, koin emas simbolik, & kapal pengangkut kas |
| **73** | Perusahaan & Pemasaran | Pelabuhan Dagang Dunia | **Pulau Bursa Rempah** | `#E3C598` / `#1E555C` / `#C84B31` | Gudang dagang bertingkat di tepi kanal, kapal uap kargo, bendera dagang warna-warni, & papan reklame kayu |
| **74** | Kualitas Produk & Merek | Pabrik Porselen & Baja | **Pulau Bengkel Presisi** | `#C5C3C6` / `#385F71` / `#D97706` | Cerobong bata rapi berembus uap putih bersih, kaca pembesar kontrol mutu, roda gigi tembaga mengkilap |
| **75** | Ekonomi & Pertumbuhan | Kepulauan Rel & Kanal | **Pulau Simpang Dagang** | `#D4C2A8` / `#1D4E89` / `#F2A541` | Persimpangan kanal kapal uap & rel kereta besi, derek pelabuhan tembaga, & jembatan angkat ganda |
| **76** | Internet & Komunikasi Digital | Menara Pemancar Aether | **Pulau Menara Sinyal Tembaga** | `#B8C5D6` / `#1C3144` / `#F4A261` | Menara antena kumparan tembaga Steampunk berpendar kilau listrik biru muda, kabel gantung, & kubah radio awal |
| **77** | Perangkat Pintar & Data | Balai Mesin Analitik | **Pulau Mesin Roda Gigi** | `#C8B8A6` / `#2B2D42` / `#E09F3E` | Mesin hitung mekanik raksasa penuh roda gigi kuningan & tuas, pipa uap mengkilap, & lampu bohlam filamen |
| **78** | Media Massa & Berita | Distrik Surat Kabar | **Pulau Menara Lonceng Berita** | `#D8CFC4` / `#2F3E46` / `#E63946` | Menara pengeras suara corong kuningan besar, kios surat kabar klasik, & burung mekanik pengantar pesan |
| **79** | Sains & Inovasi Teknologi | Pulau Laboratorium Uap | **Pulau Kubah Alkimia Sains** | `#BFD3C1` / `#243B4A` / `#4CC9F0` | Kubah kaca laboratorium, tabung reaksi uap menyala biru-emas, kincir turbin tembaga, & bola plasma mini |
| **80** | Energi & Infrastruktur Modern | Bendungan Turbin Raksasa | **Pulau Bendungan Turbin** | `#B0BEC5` / `#1B6CA8` / `#F59E0B` | Bendungan batu bertingkat dengan air terjun, kincir turbin kuningan raksasa, pipa uap, & jembatan baja lengkung |
| **81** | Bandara, Keamanan & Penerbangan | Dermaga Balon Udara | **Pulau Pelabuhan Zeppelin** | `#E8D9C5` / `#60A5FA` / `#D97706` | Menara tambat balon udara Zeppelin raksasa warna krem-tembaga, baling-baling udara, & awan lembut di bawah tebing |
| **82** | Lalu Lintas, Kendaraan & Keselamatan Jalan | Kota Lokomotif Uap | **Pulau Stasiun Lokomotif** | `#C9B8A3` / `#3D5A80` / `#C1121F` | Stasiun kereta beratap lengkung kaca, lokomotif uap tembaga hitam-merah, lampu sinyal mekanik, & rel melingkar |
| **83** | Pariwisata, Pemandangan & Akomodasi | Resor Tebing Kereta Gantung | **Pulau Grand Hotel Tebing** | `#F1DFC4` / `#2A9D8F` / `#E76F51` | Hotel klasik bergaya Alpen di puncak tebing, kereta gantung kabel tembaga, & taman balkon menghadap laut |
| **84** | Tata Ruang Kota, Bangunan & Lingkungan Hunian | Kota Bertingkat Steampunk | **Pulau Teras Tembaga** | `#D6C3B3` / `#2C3E50` / `#E09F3E` | Bangunan bertingkat batu-tembaga, lift sangkar besi terbuka, jembatan penghubung antar atap, & taman atap hijau |
| **85** | Geografi, Wilayah & Arah Spasial | Pulau Kartografi Kompas | **Pulau Kompas Raksasa** | `#E2CFA8` / `#1A535C` / `#D4AF37` | Lantai plaza bergambar mawar kompas kuningan raksasa, bola dunia berputar mekanik, & kapal penjelajah |
| **86** | Kesehatan Fisik, Gejala & Medis | Sanatorium Mata Air Kaca | **Pulau Sanatorium Botani** | `#C8E6C9` / `#2E7D6F` / `#52B788` | Rumah kaca pengobatan bergaya Victoria, taman herbal teratur, menara air bersih, & balkon berjemur cerah |
| **87** | Olahraga, Kebugaran & Semangat Kompetisi | Velodrom & Arena Uap | **Pulau Velodrom Klasik** | `#DFC9A6` / `#264653` / `#E63946` | Lintasan balap sepeda klasik (*penny-farthing*), stadion kayu-baja berpanji, & jam stopwatch raksasa |
| **88** | Kuliner, Cita Rasa & Pola Makan | Pulau Pabrik Roti & Cokelat | **Pulau Pabrik Kue Uap** | `#F3D5B5` / `#4A6FA5` / `#C85A17` | Cerobong kue hangat berbentuk teko tembaga, kincir penggiling gandum, kafe teras hangat, & toko roti klasik |
| **89** | Rumah Tangga, Perabot & Kebersihan | Desa Kincir Air Bersih | **Pulau Kincir Kebersihan** | `#D8E2DC` / `#38A3A5` / `#F4A261` | Rumah bata rapi beratap biru slate, menara air tembaga, kincir pompa air jernih, & taman bunga simetris |
| **90** | Mode, Penampilan & Kebiasaan Harian | Distrik Butik & Topi | **Pulau Butik Renda** | `#F2D7D9` / `#4A4E69` / `#C9A227` | Deretan butik etalase lengkung, lampu jalan antik, manekin topi & jas klasik, & jalan paving batu rapi |
| **91** | Film, Musik & Seni Pertunjukan | Teater Bioskop Awal | **Pulau Teater Proyektor** | `#E6CCB2` / `#2B2D42` / `#D90429` | Gedung opera & bioskop klasik beratap kubah, proyektor film gulungan kuningan, & lampu panggung hangat |
| **92** | Seni Rupa, Sastra & Estetika | Pulau Galeri Kubah | **Pulau Museum Kubah Emas** | `#EDE0D4` / `#3D5A80` / `#C9A227` | Museum seni rupa berkolom marmer & kubah kaca emas, patung perunggu di halaman, & jembatan batu artistik |
| **93** | Tradisi, Adat Istiadat & Warisan Budaya | Kota Karnaval Lampion | **Pulau Festival Balon** | `#F4D35E` / `#1D3557` / `#E63946` | Balon udara festival berwarna-warni melayang, alun-alun jam kota berhias pita, & menara lonceng warisan |
| **94** | Alam Semesta, Cuaca & Ekosistem | Stasiun Meteorologi Awan | **Pulau Balon Cuaca** | `#CFE1F2` / `#3A86FF` / `#F59E0B` | Barometer raksasa kuningan, anemometer berputar, balon pengukur cuaca, & jembatan di atas awan tipis |
| **95** | Lingkungan Hidup, Konservasi & Hewan | Cagar Kubah Konservasi | **Pulau Arboretum Kaca** | `#A7C957` / `#2A9D8F` / `#386641` | Kubah kaca raksasa berisi hutan tropis & satwa langka, kincir angin ramah lingkungan, & kolam penampung hujan |
| **96** | Hukum, Aturan & Ketertiban Umum | Istana Keadilan Batu | **Pulau Balai Timbangan** | `#D6D2C4` / `#1B3B6F` / `#B5832D` | Gedung pengadilan berkubah batu megah, patung timbangan keadilan kuningan, tangga lebar, & gerbang besi tempa |
| **97** | Isu Sosial, Kesejahteraan & Komunitas | Kota Taman Gotong Royong | **Pulau Alun-Alun Warga** | `#C7DDB5` / `#2B7A78` / `#E07A5F` | Balai warga melingkar, taman kota komunal dengan gazebo, jembatan penghubung antar pemukiman, & jam menara |
| **98** | Masalah, Risiko & Pemecahan Konflik | Dermaga Pemecah Ombak | **Pulau Benteng Pemecah Ombak** | `#B8C0C8` / `#1D3557` / `#E76F51` | Tembok pemecah ombak kokoh, mercusuar peringatan badai, bengkel perbaikan kapal uap, & pelampung suar |
| **99** | Perubahan, Tren & Dinamika Zaman | Stasiun Kereta Awan | **Pulau Rel Awan Uap** | `#E0C3A8` / `#4A6FA5` / `#F2A541` | Jembatan rel kereta uap melengkung menembus awan keemasan, lokomotif ekspres tembaga, & menara sinyal |
| **100** | Perbandingan, Penilaian & Standar Mutu | Balai Kalibrasi Presisi | **Pulau Menara Kalibrasi** | `#D5D8DC` / `#2C3E50` / `#D4AF37` | Neraca presisi raksasa di alun-alun, pengukur tekanan kuningan, menara penguji standar, & lantai kotak-kotak |
| **101** | Waktu, Durasi, Urutan & Momentum | Menara Pendulum Agung | **Pulau Pendulum Emas** | `#DFC5A0` / `#243447` / `#E9C46A` | Pendulum raksasa berayun di bawah lengkungan baja, deretan roda gigi berurutan, & jam mekanik bertingkat |
| **102** | Kuantitas, Satuan Penggolong & Proporsi | Pelabuhan Kontainer Klasik | **Pulau Timbangan Pelabuhan** | `#D2B48C` / `#1E6091` / `#CA6702` | Derek timbangan kapal raksasa, peti kargo bernomor rapi, gudang bertingkat simetris, & rel angkut pelabuhan |
| **103** | Kausalitas, Syarat & Hubungan Logis | Kota Roda Gigi Terhubung | **Pulau Rantai Mekanik** | `#C8B6A6` / `#2B4162` / `#D97706` | Rangkaian roda gigi raksasa saling menggerakkan jembatan & kincir, saluran pipa uap bercabang rapi |
| **104** | Modalitas, Derajat Penegasan & Nuansa Tutur | Menara Sinyal & Semafor | **Pulau Menara Semafor** | `#CBD5E1` / `#1E3A5F` / `#F59E0B` | Menara semafor mekanik berlengan bergerak, lampu sorot pelabuhan, & dek pengamatan 360 derajat |
| **105** | Grand Sintesis HSK 4: Wacana Akademik & Evaluasi Akhir | Ibu Kota Steampunk Awan | **Pulau Metropolis Tembaga** | `#E6C99C` / `#1B3A4B` / `#F4A261` | Kota megah Steampunk bertingkat: kubah observatorium emas, 2 balon Zeppelin melayang, kereta uap lingkar, & gerbang menuju Era Modern! |

---

## BAGIAN C — DAFTAR 170 PULAU UNIK HSK 5–6 (BAB 106 – BAB 275)

> **Status**: Menunggu finalisasi daftar judul Bab 106–275 dari `dev1` (80 Bab HSK 5 + 90 Bab HSK 6).
> Begitu daftar bab diterima dari `qa`, bagian ini akan langsung dilengkapi dengan:
> - **HSK 5 (Bab 106 – 185 | 80 Pulau Unik)**: *Era V — Metropolis Modern, Eko-Futuristik & Cyberpunk Sci-Fi*.
> - **HSK 6 (Bab 186 – 275 | 90 Pulau Unik)**: *Era VI — Fantasi Tinggi, Mitologi, Surgawi & Kosmik*.
